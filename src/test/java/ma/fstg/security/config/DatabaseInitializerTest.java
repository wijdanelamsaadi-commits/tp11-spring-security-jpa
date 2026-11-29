package ma.fstg.security.config;

import java.util.ArrayList;
import java.util.List;
import ma.fstg.security.entities.User;
import ma.fstg.security.repositories.RoleRepository;
import ma.fstg.security.repositories.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class DatabaseInitializerTest {
    private final RoleRepository roles = mock(RoleRepository.class);
    private final UserRepository users = mock(UserRepository.class);
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(4);
    private final DatabaseInitializer initializer = new DatabaseInitializer();

    @Test
    void skipsDemoAccountsWithoutTwoDistinctPasswords() throws Exception {
        initializer.init(roles, users, encoder, "", "").run();
        initializer.init(roles, users, encoder, "same-demo-value", "same-demo-value").run();

        verify(roles, never()).save(any());
        verifyNoInteractions(users);
    }

    @Test
    void createsOnlyHashedCredentialsOnAnEmptyDatabase() throws Exception {
        when(roles.save(any())).thenAnswer(call -> call.getArgument(0));
        List<User> inserted = new ArrayList<>();
        when(users.saveAll(any())).thenAnswer(call -> {
            Iterable<User> batch = call.getArgument(0);
            batch.forEach(inserted::add);
            return inserted;
        });

        initializer.init(roles, users, encoder, "admin-fixture-only", "user-fixture-only").run();

        assertEquals(List.of("admin", "user"), inserted.stream().map(User::getUsername).toList());
        assertTrue(encoder.matches("admin-fixture-only", inserted.get(0).getPassword()));
        assertTrue(encoder.matches("user-fixture-only", inserted.get(1).getPassword()));
    }
}


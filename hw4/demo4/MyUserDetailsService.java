package demo4;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.HashMap;

@Service
public class MyUserDetailsService implements UserDetailsService {
    private final Map<String, UserDetails> users = new HashMap<>();
    private final PasswordEncoder passwordEncoder;

    public MyUserDetailsService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        register("anna", "anna");
        register("bob", "bob");
        register("kate", "kate");
    }

    public void register(String login, String password) {
        users.put(login, User.withUsername(login)
                .password(passwordEncoder.encode(password))
                .roles("USER")
                .build());
    }

    @Override
    public UserDetails loadUserByUsername(String login) {
        UserDetails user = users.get(login);
        if (user == null) {
            throw new UsernameNotFoundException(login);
        }
        return user;
    }
}

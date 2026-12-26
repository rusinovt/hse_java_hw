package demo5;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class ApiController {
    @GetMapping("/api/secret")
    public String secret() {
        return "Secret";
    }

    @GetMapping("/api/profile/{login}")
    @PreAuthorize("#login == authentication.name")
    public Map<String, String> profile(@PathVariable String login) {
        return Map.of("login", login);
    }
}

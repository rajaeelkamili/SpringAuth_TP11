package ma.fstg.security.spring_security_jpa;

import ma.fstg.security.repositories.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.stream.Collectors;

@Controller
public class MainController {

    private final UserRepository userRepository;

    public MainController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/home")
    public String home() { return "home"; }

    // ── Admin ──────────────────────────────────────────
    @GetMapping("/admin/dashboard")
    public String adminDashboard() { return "admin-dashboard"; }

    @GetMapping("/admin/users")
    public String adminUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "admin-users";
    }

    @GetMapping("/admin/settings")
    public String adminSettings() { return "admin-settings"; }

    // ── User ───────────────────────────────────────────
    @GetMapping("/user/dashboard")
    public String userDashboard() { return "user-dashboard"; }

    @GetMapping("/user/profil")
    public String userProfil(Authentication authentication, Model model) {
        model.addAttribute("roles",
            authentication.getAuthorities().stream()
                .map(a -> a.getAuthority())
                .collect(Collectors.toList())
        );
        return "user-profil";
    }

    @GetMapping("/user/donnees")
    public String userDonnees() { return "user-donnees"; }
}
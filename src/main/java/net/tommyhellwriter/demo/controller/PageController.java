package net.tommyhellwriter.demo.controller;

import lombok.RequiredArgsConstructor;
import net.tommyhellwriter.demo.User;
import net.tommyhellwriter.demo.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
public class PageController {

    private final UserService userService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    // Эти методы больше не нужны, так как Spring Security отключен или настроен на permitAll
    // @PostMapping("/auth/login")
    // public String login() {
    //     return "redirect:/dashboard";
    // }

    // @GetMapping("/auth/logout")
    // public String logout() {
    //     return "redirect:/";
    // }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        User demoUser = User.builder()
                .id(1L)
                .firstName("Иван")
                .lastName("Иванов")
                .patronymic("Иванович")
                .birthDate(LocalDate.of(2000, 1, 1))
                .email("ivanov@example.com")
                .phone("+79123456789")
                .build();
        model.addAttribute("user", demoUser);
        return "dashboard";
    }

    @GetMapping("/profile")
    public String profile(Model model) {
        User demoUser = User.builder()
                .id(1L)
                .firstName("Иван")
                .lastName("Иванов")
                .patronymic("Иванович")
                .birthDate(LocalDate.of(2000, 1, 1))
                .email("ivanov@example.com")
                .phone("+79123456789")
                .build();
        model.addAttribute("user", demoUser);
        return "profile";
    }
}
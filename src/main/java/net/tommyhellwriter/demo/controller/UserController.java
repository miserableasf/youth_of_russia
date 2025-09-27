package net.tommyhellwriter.demo.controller;

import lombok.RequiredArgsConstructor;
import net.tommyhellwriter.demo.DTO.UserDto;
import net.tommyhellwriter.demo.User;
import net.tommyhellwriter.demo.UserFilterRequest;
import net.tommyhellwriter.demo.service.RoleService;
import net.tommyhellwriter.demo.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final RoleService roleService;

    @GetMapping
    public String showUsersPage(@ModelAttribute UserFilterRequest filterRequest, Model model) {
        List<User> users;

        if (hasFilterParameters(filterRequest)) {
            users = userService.filterUsers(filterRequest);
        } else {
            users = userService.getActiveUsers();
        }

        List<UserDto> userDtos = users.stream()
                .map(userService::convertToDto)
                .collect(Collectors.toList());

        model.addAttribute("users", userDtos);
        model.addAttribute("filterRequest", filterRequest);
        model.addAttribute("roles", roleService.getActiveRoles());
        model.addAttribute("userDto", new UserDto());

        return "users";
    }

    @PostMapping("/filter")
    public String filterUsers(@ModelAttribute UserFilterRequest filterRequest, Model model) {
        List<User> users = userService.filterUsers(filterRequest);
        List<UserDto> userDtos = users.stream()
                .map(userService::convertToDto)
                .collect(Collectors.toList());

        model.addAttribute("users", userDtos);
        model.addAttribute("filterRequest", filterRequest);
        model.addAttribute("roles", roleService.getActiveRoles());
        model.addAttribute("userDto", new UserDto());

        return "users";
    }

    @PostMapping("/create")
    public String createUser(@Valid @ModelAttribute UserDto userDto,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("users", userService.getActiveUsers().stream()
                    .map(userService::convertToDto)
                    .collect(Collectors.toList()));
            model.addAttribute("filterRequest", new UserFilterRequest());
            model.addAttribute("roles", roleService.getActiveRoles());
            return "users";
        }

        userService.createUser(userDto);
        redirectAttributes.addFlashAttribute("successMessage", "Пользователь успешно добавлен!");

        return "redirect:/users";
    }

    @GetMapping("/role/{roleName}")
    public String getUsersByRole(@PathVariable String roleName, Model model) {
        List<User> users = userService.getUsersByRole(roleName);
        List<UserDto> userDtos = users.stream()
                .map(userService::convertToDto)
                .collect(Collectors.toList());

        UserFilterRequest filterRequest = UserFilterRequest.builder().build();

        model.addAttribute("users", userDtos);
        model.addAttribute("filterRequest", filterRequest);
        model.addAttribute("roles", roleService.getActiveRoles());
        model.addAttribute("userDto", new UserDto());

        return "users";
    }

    private boolean hasFilterParameters(UserFilterRequest filterRequest) {
        return (filterRequest.getRoleIds() != null && !filterRequest.getRoleIds().isEmpty()) ||
                (filterRequest.getFirstName() != null && !filterRequest.getFirstName().isEmpty()) ||
                (filterRequest.getLastName() != null && !filterRequest.getLastName().isEmpty()) ||
                filterRequest.getMinAge() != null ||
                filterRequest.getMaxAge() != null ||
                filterRequest.getActive() != null ||
                (filterRequest.getSearchTerm() != null && !filterRequest.getSearchTerm().isEmpty());
    }
}
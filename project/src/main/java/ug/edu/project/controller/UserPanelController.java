package ug.edu.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;
import ug.edu.project.dto.CreateUserDto;
import ug.edu.project.service.UserService;

@Controller
@RequestMapping("/panel/users")
public class UserPanelController {
    private final UserService userService;

    public UserPanelController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getUsers());
        model.addAttribute("userForm", new CreateUserDto("", ""));
        return "users";
    }

    @PostMapping
    public String addUser(@Valid @ModelAttribute("userForm") CreateUserDto userForm, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("users", userService.getUsers());
            return "users";
        }
        userService.createUser(userForm);
        return "redirect:/panel/users";
    }
}

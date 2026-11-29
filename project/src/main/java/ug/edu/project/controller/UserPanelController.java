package ug.edu.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import ug.edu.project.dto.CreateUserDto;
import ug.edu.project.entity.UserStatus;
import ug.edu.project.service.UserService;

@Controller
@RequestMapping("/panel/users")
public class UserPanelController {
    private final UserService userService;

    public UserPanelController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "Wyświetl panel użytkowników", description = "Renderuje stronę HTML z listą użytkowników i formularzem dodawania")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Wyrenderowano stronę z listą użytkowników")
    })
    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.getUsers());
        model.addAttribute("userForm", new CreateUserDto("", "", null, UserStatus.ACTIVE));
        return "users";
    }

    @Operation(summary = "Dodaj użytkownika z formularza", description = "Waliduje formularz i po zapisie przekierowuje na listę użytkowników (PRG)")
    @ApiResponses({
        @ApiResponse(responseCode = "302", description = "Zapisano użytkownika i przekierowano na listę"),
        @ApiResponse(responseCode = "200", description = "Zwrócono formularz z błędami walidacji")
    })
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

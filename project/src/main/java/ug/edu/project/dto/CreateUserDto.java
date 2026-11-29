package ug.edu.project.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import ug.edu.project.entity.UserStatus;

public record CreateUserDto(
    @NotBlank(message = "Nazwa użytkownika nie może być pusta")
    @Size(min = 3, max = 50, message = "Nazwa użytkownika musi mieć od 3 do 50 znaków")
    String username,

    @NotBlank(message = "Adres e-mail nie może być pusty")
    @Email(message = "Niepoprawny format adresu e-mail")
    String email,

    @NotNull(message = "Wiek jest wymagany")
    @Min(value = 13, message = "Wiek musi wynosić co najmniej 13 lat")
    @Max(value = 120, message = "Wiek może wynosić maksymalnie 120 lat")
    Integer age,

    UserStatus status
) {
}

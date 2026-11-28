package ug.edu.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreatePostDto(
    @NotNull(message = "Id autora jest wymagane")
    @Positive(message = "Id autora musi być liczbą dodatnią")
    Integer authorId,

    @NotBlank(message = "Treść posta nie może być pusta")
    @Size(max = 5000, message = "Treść posta może mieć maksymalnie 5000 znaków")
    String content
) {
}

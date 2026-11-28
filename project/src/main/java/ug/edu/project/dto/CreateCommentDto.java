package ug.edu.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateCommentDto(
    @NotNull(message = "Id autora jest wymagane")
    @Positive(message = "Id autora musi być liczbą dodatnią")
    Integer authorId,

    @NotBlank(message = "Treść komentarza nie może być pusta")
    @Size(max = 1000, message = "Treść komentarza może mieć maksymalnie 1000 znaków")
    String content
) {
}

package ug.edu.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCommentDto(
    @NotBlank(message = "Treść komentarza nie może być pusta")
    @Size(max = 1000, message = "Treść komentarza może mieć maksymalnie 1000 znaków")
    String content
) {
}

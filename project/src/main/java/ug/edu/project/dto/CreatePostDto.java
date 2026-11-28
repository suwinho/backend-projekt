package ug.edu.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class CreatePostDto {
    @Positive(message = "Id autora musi być liczbą dodatnią")
    private int authorId;

    @NotBlank(message = "Treść posta nie może być pusta")
    @Size(max = 5000, message = "Treść posta może mieć maksymalnie 5000 znaków")
    private String content;

    public CreatePostDto() {
    }

    public CreatePostDto(int authorId, String content) {
        this.authorId = authorId;
        this.content = content;
    }

    public int getAuthorId() {
        return authorId;
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

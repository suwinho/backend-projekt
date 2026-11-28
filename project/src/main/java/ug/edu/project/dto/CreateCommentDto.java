package ug.edu.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class CreateCommentDto {
    @NotNull(message = "Id autora jest wymagane")
    @Positive(message = "Id autora musi być liczbą dodatnią")
    private Integer authorId;

    @NotBlank(message = "Treść komentarza nie może być pusta")
    @Size(max = 1000, message = "Treść komentarza może mieć maksymalnie 1000 znaków")
    private String content;

    public CreateCommentDto() {
    }

    public CreateCommentDto(String content) {
        this.content = content;
    }

    public CreateCommentDto(Integer authorId, String content) {
        this.authorId = authorId;
        this.content = content;
    }

    public Integer getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Integer authorId) {
        this.authorId = authorId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

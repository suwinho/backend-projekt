package ug.edu.project.dto;

import java.util.Date;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ShowPostDto {
    @Positive(message = "Id posta musi być liczbą dodatnią")
    private Integer id;

    @Positive(message = "Id autora musi być liczbą dodatnią")
    private int authorId;

    @NotBlank(message = "Treść posta nie może być pusta")
    @Size(max = 5000, message = "Treść posta może mieć maksymalnie 5000 znaków")
    private String content;

    @NotNull(message = "Data publikacji jest wymagana")
    private Date postedAt;

    public ShowPostDto() {
    }

    public ShowPostDto(Integer id, int authorId, String content, Date postedAt) {
        this.id = id;
        this.authorId = authorId;
        this.content = content;
        this.postedAt = postedAt;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Date getPostedAt() {
        return postedAt;
    }

    public void setPostedAt(Date postedAt) {
        this.postedAt = postedAt;
    }
}

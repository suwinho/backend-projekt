package ug.edu.project.dto;

import java.util.Date;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ShowCommentDto {
    @Positive(message = "Id komentarza musi być liczbą dodatnią")
    private Integer id;

    @NotBlank(message = "Treść komentarza nie może być pusta")
    @Size(max = 1000, message = "Treść komentarza może mieć maksymalnie 1000 znaków")
    private String content;

    @NotNull(message = "Data publikacji jest wymagana")
    private Date postedAt;

    public ShowCommentDto() {
    }

    public ShowCommentDto(Integer id, String content, Date postedAt) {
        this.id = id;
        this.content = content;
        this.postedAt = postedAt;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

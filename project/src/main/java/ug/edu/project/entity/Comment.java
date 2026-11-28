package ug.edu.project.entity;

import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Positive(message = "Id autora musi być liczbą dodatnią")
    private int authorId;

    @NotBlank(message = "Treść komentarza nie może być pusta")
    @Size(max = 1000, message = "Treść komentarza może mieć maksymalnie 1000 znaków")
    private String content;

    @NotNull(message = "Data publikacji jest wymagana")
    private Date postedAt;

    public Comment() {
    }

    public Comment(Integer id, int authorId, String content, Date postedAt) {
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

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
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Positive(message = "Id autora musi być liczbą dodatnią")
    private int authorId;

    @NotBlank(message = "Treść posta nie może być pusta")
    @Size(max = 5000, message = "Treść posta może mieć maksymalnie 5000 znaków")
    private String content;

    @NotNull(message = "Data publikacji jest wymagana")
    private Date postedAt;

    public Post() {
    }

    public Post(Integer id, int authodId, String content, Date postedAt) {
        this.id = id;
        this.authorId = authodId;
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

    public int getAuthodId() {
        return authorId;
    }

    public void setAuthodId(int authodId) {
        this.authorId = authodId;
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

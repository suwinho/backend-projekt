package ug.edu.project.dto;

import java.util.Date;

public record ShowPostDto(
    Integer id,
    Integer authorId,
    String content,
    Date postedAt
) {
}

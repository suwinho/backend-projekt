package ug.edu.project.dto;

import java.util.Date;

public record ShowCommentDto(
    Integer id,
    String content,
    Date postedAt
) {
}

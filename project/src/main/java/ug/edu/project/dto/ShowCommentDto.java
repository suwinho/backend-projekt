package ug.edu.project.dto;

import java.time.LocalDateTime;

public record ShowCommentDto(
    Integer id,
    String content,
    String authorUsername,
    LocalDateTime postedAt
) {
}

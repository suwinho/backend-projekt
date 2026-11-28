package ug.edu.project.dto;

import java.util.Date;

public record ShowUserDto(
    Integer id,
    String username,
    String email,
    Date createdAt
) {
}

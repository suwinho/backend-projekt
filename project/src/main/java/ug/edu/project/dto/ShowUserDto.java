package ug.edu.project.dto;

import java.util.Date;

import ug.edu.project.entity.UserStatus;

public record ShowUserDto(
    Integer id,
    String username,
    String email,
    Integer age,
    UserStatus status,
    Date createdAt
) {
}

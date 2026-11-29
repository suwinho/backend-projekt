package ug.edu.project.mapper;

import org.springframework.stereotype.Component;

import ug.edu.project.dto.CreateUserDto;
import ug.edu.project.dto.ShowUserDto;
import ug.edu.project.entity.User;
import ug.edu.project.entity.UserStatus;

@Component
public class UserMapper {
    public User toEntity(CreateUserDto dto) {
        User user = new User();
        user.setUsername(dto.username());
        user.setEmail(dto.email());
        user.setAge(dto.age());
        user.setStatus(dto.status() != null ? dto.status() : UserStatus.ACTIVE);
        return user;
    }

    public User toEntity(ShowUserDto dto) {
        User user = new User();
        user.setId(dto.id());
        user.setUsername(dto.username());
        user.setEmail(dto.email());
        user.setAge(dto.age());
        user.setStatus(dto.status());
        user.setCreatedAt(dto.createdAt());
        return user;
    }

    public CreateUserDto toCreateDto(User user) {
        return new CreateUserDto(user.getUsername(), user.getEmail(), user.getAge(), user.getStatus());
    }

    public ShowUserDto toShowDto(User user) {
        return new ShowUserDto(
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getAge(),
            user.getStatus(),
            user.getCreatedAt()
        );
    }
}

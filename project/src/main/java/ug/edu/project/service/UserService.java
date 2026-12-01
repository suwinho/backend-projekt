package ug.edu.project.service;

import java.util.Date;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import ug.edu.project.dto.CreateUserDto;
import ug.edu.project.dto.ShowUserDto;
import ug.edu.project.entity.User;
import ug.edu.project.entity.UserStatus;
import ug.edu.project.mapper.UserMapper;
import ug.edu.project.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public List<ShowUserDto> getUsers() {
        return userRepository.findAll().stream().map(userMapper::toShowDto).toList();
    }

    public Page<ShowUserDto> getUsers(Pageable pageable, UserStatus status) {
        if (status != null) {
            return userRepository.findByStatus(status, pageable).map(userMapper::toShowDto);
        }
        return userRepository.findAll(pageable).map(userMapper::toShowDto);
    }

    public ShowUserDto getUserById(Integer Id) {
        return userRepository.findById(Id).map(userMapper::toShowDto)
            .orElseThrow(() -> new EntityNotFoundException("Not found user with this id " + Id));
    }

    public ShowUserDto createUser(CreateUserDto dto) {
        User user = userMapper.toEntity(dto);
        user.setCreatedAt(new Date());
        return userMapper.toShowDto(userRepository.save(user));
    }

    public ShowUserDto updateUser(Integer id, CreateUserDto dto) {
        User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Not found user with this id " + id));
        if (user.getStatus() == UserStatus.BLOCKED) {
            throw new IllegalStateException("Zablokowanego użytkownika nie można modyfikować");
        }
        user.setUsername(dto.username());
        user.setEmail(dto.email());
        user.setAge(dto.age());
        if (dto.status() != null) {
            user.setStatus(dto.status());
        }
        return userMapper.toShowDto(userRepository.save(user));
    }

    public void deleteUser(Integer id) {
        User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Not found user with this id " + id));
        userRepository.delete(user);
    }
}

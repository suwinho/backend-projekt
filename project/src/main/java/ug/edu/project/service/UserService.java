package ug.edu.project.service;

import java.util.Date;
import java.util.List;

import jakarta.persistence.EntityNotFoundException;
import ug.edu.project.dto.CreateUserDto;
import ug.edu.project.dto.ShowUserDto;
import ug.edu.project.entity.User;
import ug.edu.project.mapper.UserMapper;
import ug.edu.project.repository.UserRepository;

public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public List<ShowUserDto> getPosts() {
        return userRepository.findAll().stream().map(userMapper::toShowDto).toList();
    }

    public ShowUserDto getPostById(Integer Id) {
        return userRepository.findById(Id).map(userMapper::toShowDto)
            .orElseThrow(() -> new EntityNotFoundException("Not found user with this id " + Id));
    }

    public ShowUserDto createPostDto(CreateUserDto dto) {
        User user = userMapper.toEntity(dto);
        user.setCreatedAt(new Date());
        return userMapper.toShowDto(userRepository.save(user));
    }

    public ShowUserDto updateUser(Integer id, CreateUserDto dto) {
        User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Not found user with this id " + id));
        user.setUsername(dto.username());
        user.setEmail(dto.email());
        return userMapper.toShowDto(userRepository.save(user));
    }

    public void deletePost(Integer id) {
        User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Not found user with this id " + id));
        userRepository.delete(user);
    }
}

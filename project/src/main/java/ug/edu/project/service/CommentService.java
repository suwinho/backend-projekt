package ug.edu.project.service;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import ug.edu.project.dto.CreateCommentDto;
import ug.edu.project.dto.ShowCommentDto;
import ug.edu.project.entity.Comment;
import ug.edu.project.entity.User;
import ug.edu.project.mapper.CommentMapper;
import ug.edu.project.repository.CommentRepository;
import ug.edu.project.repository.UserRepository;

@Service 
public class CommentService {
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;

    public CommentService(CommentRepository commentRepository, UserRepository userRepository, CommentMapper commentMapper) {
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
        this.commentMapper = commentMapper;
    }

    public List<ShowCommentDto> getComments() {
        return commentRepository.findAllWithAuthor();
    }

    public ShowCommentDto getCommentById(Integer id) {
        Comment comment = commentRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Comment not found: " + id));
        return commentMapper.toShowDto(comment);
    }

    public ShowCommentDto createComment(CreateCommentDto dto) {
        Comment comment = commentMapper.toEntity(dto);
        comment.setPostedAt(LocalDateTime.now());
        return commentMapper.toShowDto(commentRepository.save(comment));
    }

    public ShowCommentDto updateComment(Integer id, CreateCommentDto dto) {
        Comment comment = commentRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Comment not found: " + id));
        comment.setContent(dto.content());
        return commentMapper.toShowDto(commentRepository.save(comment));
    }

    public void deleteComment(Integer id) {
        Comment comment = commentRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Comment not found: " + id));
        commentRepository.delete(comment);
    }

    public List<ShowCommentDto> getCommentsByUserId(Integer userId) {
    if (!userRepository.existsById(userId)) {
        throw new EntityNotFoundException("Not found user with id: " + userId);
    }
    return commentRepository.findByAuthorId(userId).stream()
            .map(commentMapper::toShowDto)
            .toList();
    }
    
    public ShowCommentDto addComment(Integer userId, CreateCommentDto dto) {
        User author = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("Not found user with id: " + userId));
    
        Comment comment = new Comment();
        comment.setAuthor(author);
        comment.setContent(dto.content());
        comment.setPostedAt(LocalDateTime.now());
    
        Comment saved = commentRepository.save(comment);
        return commentMapper.toShowDto(saved);
    }
}

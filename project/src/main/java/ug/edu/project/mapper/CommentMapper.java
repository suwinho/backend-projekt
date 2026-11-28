package ug.edu.project.mapper;

import org.springframework.stereotype.Component;

import ug.edu.project.dto.CreateCommentDto;
import ug.edu.project.dto.ShowCommentDto;
import ug.edu.project.entity.Comment;

@Component 
public class CommentMapper {
    public Comment toEntity(CreateCommentDto dto) {
        Comment comment = new Comment();
        comment.setAuthorId(dto.getAuthorId());
        comment.setContent(dto.getContent());
        return comment;
    }

    public Comment toEntity(ShowCommentDto dto) {
        Comment comment = new Comment();
        comment.setContent(dto.getContent());
        comment.setPostedAt(dto.getPostedAt());
        return comment;
    }

    public CreateCommentDto toCreateDto(Comment comment) {
        CreateCommentDto dto = new CreateCommentDto();
        dto.setContent(comment.getContent());
        return dto;
    }

    public ShowCommentDto toShowDto(Comment comment) {
        ShowCommentDto dto = new ShowCommentDto();
        dto.setId(comment.getId());
        dto.setContent(comment.getContent());
        dto.setPostedAt(comment.getPostedAt());
        return dto;
    }    
}
 
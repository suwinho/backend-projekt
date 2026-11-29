package ug.edu.project.mapper;

import org.springframework.stereotype.Component;

import ug.edu.project.dto.CreateCommentDto;
import ug.edu.project.dto.ShowCommentDto;
import ug.edu.project.entity.Comment;

@Component
public class CommentMapper {
    public Comment toEntity(CreateCommentDto dto) {
        Comment comment = new Comment();
        comment.setContent(dto.content());
        return comment;
    }

    public Comment toEntity(ShowCommentDto dto) {
        Comment comment = new Comment();
        comment.setId(dto.id());
        comment.setContent(dto.content());
        comment.setPostedAt(dto.postedAt());
        return comment;
    }

    public CreateCommentDto toCreateDto(Comment comment) {
        return new CreateCommentDto(comment.getContent());
    }

    public ShowCommentDto toShowDto(Comment comment) {
        return new ShowCommentDto(
            comment.getId(),
            comment.getContent(),
            comment.getAuthor().getUsername(),
            comment.getPostedAt()
        );
    }
}

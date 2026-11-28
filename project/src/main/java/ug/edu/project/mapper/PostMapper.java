package ug.edu.project.mapper;

import org.springframework.stereotype.Component;

import ug.edu.project.dto.CreatePostDto;
import ug.edu.project.dto.ShowPostDto;
import ug.edu.project.entity.Post;

@Component
public class PostMapper {
    public Post toEntity(CreatePostDto dto) {
        Post post = new Post();
        if (dto.authorId() != null) {
            post.setAuthorId(dto.authorId());
        }
        post.setContent(dto.content());
        return post;
    }

    public Post toEntity(ShowPostDto dto) {
        Post post = new Post();
        post.setId(dto.id());
        if (dto.authorId() != null) {
            post.setAuthorId(dto.authorId());
        }
        post.setContent(dto.content());
        post.setPostedAt(dto.postedAt());
        return post;
    }

    public CreatePostDto toCreateDto(Post post) {
        return new CreatePostDto(post.getAuthorId(), post.getContent());
    }

    public ShowPostDto toShowDto(Post post) {
        return new ShowPostDto(
            post.getId(),
            post.getAuthorId(),
            post.getContent(),
            post.getPostedAt()
        );
    }
}

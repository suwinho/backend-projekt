package ug.edu.project.service;

import java.util.Date;
import java.util.List;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import ug.edu.project.dto.CreateCommentDto;
import ug.edu.project.dto.CreatePostDto;
import ug.edu.project.dto.ShowPostDto;
import ug.edu.project.entity.Post;
import ug.edu.project.mapper.PostMapper;
import ug.edu.project.repository.PostRepository;

public class PostService {
    private final PostRepository postRepository;
    private final PostMapper postMapper;

    public PostService(PostRepository postRepository, PostMapper postMapper) {
        this.postRepository = postRepository;
        this.postMapper =  postMapper;
    }

    public List<ShowPostDto> getPosts() {
        return postRepository.findAll().stream().map(postMapper::toShowDto).toList();
    }

    public ShowPostDto getPostById(Integer Id) {
        return postRepository.findById(Id).map(postMapper::toShowDto)
            .orElseThrow(() -> new EntityNotFoundException("Not found post with this id " + Id));
    }

    public ShowPostDto createPostDto(CreatePostDto dto) {
        Post post = postMapper.toEntity(dto);
        post.setPostedAt(new Date());
        return postMapper.toShowDto(postRepository.save(post));
    }

    public ShowPostDto updatePost(Integer id, CreatePostDto dto) {
        Post post = postRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Not found post with this id " + id));
        post.setContent(dto.content());
        return postMapper.toShowDto(postRepository.save(post));
    }

    public void deletePost(Integer id) {
        Post post = postRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Not found post with this id " + id));
        postRepository.delete(post);
    }
}

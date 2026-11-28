package ug.edu.project.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import ug.edu.project.dto.CreatePostDto;
import ug.edu.project.dto.ShowPostDto;
import ug.edu.project.service.PostService;

@RestController 
@RequestMapping("/posts")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("")
    public ResponseEntity<List<ShowPostDto>> getPosts() {
        List<ShowPostDto> dto = postService.getPosts();
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShowPostDto> getUserById(@PathVariable Integer id) {
        return ResponseEntity.ok(postService.getPostById(id));
    }

    @PostMapping
    public ResponseEntity<ShowPostDto> createUser(@Valid @RequestBody CreatePostDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(postService.createPostDto(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ShowPostDto> updateUser(@PathVariable Integer id, @Valid @RequestBody CreatePostDto dto) {
        return ResponseEntity.ok(postService.updatePost(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}

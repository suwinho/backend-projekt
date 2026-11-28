package ug.edu.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ug.edu.project.entity.Post;

public interface PostRepository extends JpaRepository<Post, Integer> {
}

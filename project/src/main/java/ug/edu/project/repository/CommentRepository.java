package ug.edu.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ug.edu.project.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Integer> {
}

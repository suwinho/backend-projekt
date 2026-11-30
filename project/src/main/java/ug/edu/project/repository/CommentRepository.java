package ug.edu.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ug.edu.project.dto.ShowCommentDto;
import ug.edu.project.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Integer> {
    @Query(
        value = "SELECT c.id, c.content, u.username, c.posted_at FROM comment c INNER JOIN users u ON c.author_id = u.id",
        nativeQuery = true
    )
    List<ShowCommentDto> findAllWithAuthor();

    @Query(
        value = "SELECT c.id, c.content, u.username, c.posted_at FROM comment c INNER JOIN users u ON c.author_id = u.id WHERE c.author_id = :authorId",
        nativeQuery = true
    )
    List<ShowCommentDto> findByAuthorId(@Param("authorId") Integer authorId);
}

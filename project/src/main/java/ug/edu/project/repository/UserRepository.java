package ug.edu.project.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import ug.edu.project.entity.User;
import ug.edu.project.entity.UserStatus;

public interface UserRepository extends JpaRepository<User, Integer> {
    Page<User> findByStatus(UserStatus status, Pageable pageable);
}

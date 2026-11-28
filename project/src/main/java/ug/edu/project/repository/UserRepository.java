package ug.edu.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ug.edu.project.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
}

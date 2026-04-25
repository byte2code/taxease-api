package com.codingNinjas.taxEase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codingNinjas.taxEase.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}

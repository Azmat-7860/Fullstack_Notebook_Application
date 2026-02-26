package com.ak.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ak.entity.UsersEntity;

public interface UserRepository extends JpaRepository<UsersEntity, Integer> {
	public Optional<UsersEntity> findByUserEmail(String email);// using in login to find by email
}

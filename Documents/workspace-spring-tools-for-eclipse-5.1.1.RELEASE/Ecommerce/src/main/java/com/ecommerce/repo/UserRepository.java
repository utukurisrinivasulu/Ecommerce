package com.ecommerce.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity,Integer> {
	boolean existsByEmail(String email);
	UserEntity findByEmail(String email);

}

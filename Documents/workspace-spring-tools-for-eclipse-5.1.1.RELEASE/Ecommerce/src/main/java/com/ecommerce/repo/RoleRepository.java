package com.ecommerce.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.entity.RoleEntity;

public interface RoleRepository extends JpaRepository<RoleEntity,Integer> {
	boolean existsByName(String name);
	public RoleEntity findByName(String name);
}

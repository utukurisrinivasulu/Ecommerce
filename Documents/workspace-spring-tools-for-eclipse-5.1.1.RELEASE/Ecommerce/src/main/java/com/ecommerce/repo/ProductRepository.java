package com.ecommerce.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.entity.productEntity;

public interface ProductRepository extends JpaRepository<productEntity,Integer> {
public List<productEntity>findByCategoryCategoryId(Integer categoryId);	

}

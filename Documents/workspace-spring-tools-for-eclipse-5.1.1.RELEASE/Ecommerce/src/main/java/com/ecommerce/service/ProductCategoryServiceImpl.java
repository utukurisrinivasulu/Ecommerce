package com.ecommerce.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.entity.ProductCategoryEntity;
import com.ecommerce.model.ProductCategoryRequestDto;
import com.ecommerce.model.ProductCategoryResponseDto;
import com.ecommerce.repo.ProductCategoryRepository;
@Service
public class ProductCategoryServiceImpl implements ProductCategoryService {
	@Autowired
	private ProductCategoryRepository repo;
	@Override
	public ProductCategoryResponseDto createCategory(ProductCategoryRequestDto requestDto) {
	if(requestDto==null)
	{
		throw new IllegalArgumentException("Request cannot be null");
	}
	if(requestDto.getCategoryDescription()==null || requestDto.getCategoryDescription().isEmpty())
	{
		throw new IllegalArgumentException("Category description is required");
	}
	ProductCategoryEntity entity=new ProductCategoryEntity();
	entity.setCategoryDescription(requestDto.getCategoryDescription());
	entity.setActivesw(requestDto.getActivesw());
	entity.setCreatedBy(requestDto.getCreatedBy());
	entity.setUpdatedBy(requestDto.getUpdatedBy());
	ProductCategoryEntity save = repo.save(entity);
	ProductCategoryResponseDto responseDto=new ProductCategoryResponseDto();
	responseDto.setCategoryid(save.getCategoryid());
	responseDto.setCategoryDescription(save.getCategoryDescription());
	responseDto.setCreatedBy(save.getCreatedBy());
	responseDto.setActivesw(save.getActivesw());
	responseDto.setUpdatedBy(save.getUpdatedBy());
	responseDto.setCreatedDate(save.getCreatedDate());
	responseDto.setUpdateDate(save.getUpdateDate());
		return responseDto;
	}
	public List<ProductCategoryResponseDto>getAllCategories()
	{
		List<ProductCategoryEntity> all = repo.findAll();
		if(all.isEmpty())
		{
			throw new IllegalArgumentException("No categories found");
		}
		List<ProductCategoryResponseDto>responseList=new ArrayList<>();
		for(ProductCategoryEntity entity:all)
		{
			ProductCategoryResponseDto dto=new ProductCategoryResponseDto();
			dto.setCategoryid(entity.getCategoryid());
			dto.setCategoryDescription(entity.getCategoryDescription());
			dto.setActivesw(entity.getActivesw());
			dto.setCreatedBy(entity.getCreatedBy());
			dto.setUpdatedBy(entity.getUpdatedBy());
			dto.setCreatedDate(entity.getCreatedDate());
			dto.setUpdateDate(entity.getUpdateDate());
		responseList.add(dto);
		}
		return responseList;
		
	}
	@Override
	public ProductCategoryResponseDto updateCategory(Integer categoryId, ProductCategoryRequestDto requestDto) {
	if(categoryId==null || categoryId<=0)
	{
		throw new IllegalArgumentException("Invalid category id");
	}
	if(requestDto==null || requestDto.getCategoryDescription()==null || requestDto.getCategoryDescription().trim().isEmpty())
	{
		throw new IllegalArgumentException("Category description is required");
	}
	Optional<ProductCategoryEntity>optional=repo.findById(categoryId);
	if(optional.isPresent())
	{
		ProductCategoryEntity entity = optional.get();
		entity.setCategoryDescription(requestDto.getCategoryDescription());
		entity.setActivesw(requestDto.getActivesw());
		entity.setUpdatedBy(requestDto.getUpdatedBy());
		ProductCategoryEntity save = repo.save(entity);
		ProductCategoryResponseDto updated= new ProductCategoryResponseDto();
		updated.setCategoryid(save.getCategoryid());	
		updated.setCategoryDescription(save.getCategoryDescription());
		updated.setActivesw(save.getActivesw());
		updated.setCreatedBy(save.getCreatedBy());
		updated.setUpdatedBy(save.getUpdatedBy());
		updated.setUpdateDate(save.getUpdateDate());
		return updated;
		}
		throw new IllegalArgumentException("Category not found with id::"+categoryId);
	}
	public ProductCategoryResponseDto getCategoryById(Integer categoryId)
	{
		if(categoryId==null || categoryId<=0)
		{
			throw new IllegalArgumentException("Invalid category id");
		}
		Optional<ProductCategoryEntity>optional = repo.findById(categoryId);
		if(optional.isPresent())
		{
			ProductCategoryEntity entity = optional.get();
			ProductCategoryResponseDto dto=new ProductCategoryResponseDto();
			dto.setCategoryid(entity.getCategoryid());
			dto.setCategoryDescription(entity.getCategoryDescription());
			dto.setActivesw(entity.getActivesw());
			dto.setCreatedBy(entity.getCreatedBy());
			dto.setUpdatedBy(entity.getUpdatedBy());
			dto.setCreatedDate(entity.getCreatedDate());
			dto.setUpdateDate(entity.getUpdateDate());
			return dto;
		}
		throw new IllegalArgumentException(
                "Category not found with id : "
                        + categoryId);
	}
	@Override
	public ProductCategoryResponseDto getCategoryByName(String categoryName) {
		if(categoryName==null || categoryName.trim().isEmpty())
		{
			throw new IllegalArgumentException("Category name cannot be empty");
		}
		ProductCategoryEntity entity = repo.findByCategoryDescription(categoryName);
		if(entity!=null)
		{
			ProductCategoryResponseDto dto=new ProductCategoryResponseDto();
			dto.setCategoryid(entity.getCategoryid());
			dto.setCategoryDescription(entity.getCategoryDescription());
			dto.setActivesw(entity.getActivesw());
			dto.setCreatedBy(entity.getCreatedBy());
			dto.setUpdatedBy(entity.getUpdatedBy());
			dto.setCreatedDate(entity.getCreatedDate());
			dto.setUpdateDate(entity.getUpdateDate());
			return dto;
		}
		return null;
	}
	@Override
	public String deleteCategory(Integer categoryId)
	{
		if(categoryId==null || categoryId<=0)
		{
			throw new IllegalArgumentException("Invalid category id");
		}
		Optional<ProductCategoryEntity> byId = repo.findById(categoryId);
		if(byId.isPresent())
		{
			repo.deleteById(categoryId);
			return"Category deleted successfully";
		}
		throw new IllegalArgumentException("Category not found with id"+categoryId);
	}

}

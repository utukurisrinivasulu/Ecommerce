package com.ecommerce.service;

import java.util.List;

import com.ecommerce.model.ProductCategoryRequestDto;
import com.ecommerce.model.ProductCategoryResponseDto;

public interface ProductCategoryService {
	public ProductCategoryResponseDto createCategory(ProductCategoryRequestDto requestDto);
	public List<ProductCategoryResponseDto>getAllCategories();
	public ProductCategoryResponseDto updateCategory(Integer categoryId,ProductCategoryRequestDto requestDto);
	public ProductCategoryResponseDto getCategoryById(Integer categoryId);
	public ProductCategoryResponseDto getCategoryByName(String categoryName);
	public String deleteCategory(Integer categoryId);
	

}

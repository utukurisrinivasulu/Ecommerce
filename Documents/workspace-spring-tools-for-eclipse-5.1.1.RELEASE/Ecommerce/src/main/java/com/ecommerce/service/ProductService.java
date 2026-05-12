package com.ecommerce.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.model.ProductRequestDto;
import com.ecommerce.model.ProductResponseDto;

public interface ProductService {
public ProductResponseDto createProduct(Integer categoryId,ProductRequestDto productDto,MultipartFile productImage)throws Exception;
//public ProductResponseDto updateProduct(Integer productId,ProductRequestDto productDto,MultipartFile productImage)throws Exception;
public List<ProductResponseDto> getAllProducts();
public List<ProductResponseDto>getAllProductsByCategoryId(Integer categoryId);
public ProductResponseDto getProductbyId(Integer productId);


}

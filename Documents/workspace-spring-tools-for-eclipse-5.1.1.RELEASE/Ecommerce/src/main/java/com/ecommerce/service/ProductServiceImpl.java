package com.ecommerce.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.entity.ProductCategoryEntity;
import com.ecommerce.entity.productEntity;
import com.ecommerce.model.ProductRequestDto;
import com.ecommerce.model.ProductResponseDto;
import com.ecommerce.repo.ProductCategoryRepository;
import com.ecommerce.repo.ProductRepository;
@Service
public class ProductServiceImpl implements ProductService {
	@Value("${app.images.upload-dir}")
private String imagesUploadDir;
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private ProductCategoryRepository productCategoryRepository;
	@Override
	public ProductResponseDto createProduct(Integer categoryId, ProductRequestDto productDto,
			MultipartFile productImage) throws Exception {
		ProductCategoryEntity category =
	            productCategoryRepository.findById(categoryId)
	                    .orElseThrow(() ->
	                            new RuntimeException("Category not found"));
		String originalFilename = productImage.getOriginalFilename();
		Path filePath=Paths.get(imagesUploadDir,originalFilename);
		if(!Files.exists(filePath))
		{
			try
			{
			Files.createDirectories(filePath.getParent());
		}
			catch(Exception e)
			{
				throw new RuntimeException("Failed to save prodcut image",e);
			}
		}
		Files.copy(productImage.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
		//productDto.setImageUrl(filePath.toString());
		productEntity entity=new productEntity();
		entity.setName(productDto.getName());
		entity.setDescription(productDto.getDescription());
		entity.setTitle(productDto.getTitle());
		entity.setUnitprice(productDto.getUnitprice());
		entity.setUnitsStock(productDto.getUnitsStock());
		entity.setCreatedBy(productDto.getCreatedBy());
		entity.setImageUrl(filePath.toString());
		entity.setActive(true);
		entity.setCategory(category);
		productEntity save = productRepository.save(entity);
		ProductResponseDto responseDto=new ProductResponseDto();
		responseDto.setProductId(save.getProductId());
		responseDto.setName(save.getName());
		responseDto.setDescription(save.getDescription());
		responseDto.setTitle(save.getTitle());
		responseDto.setUnitprice(save.getUnitprice());
		responseDto.setImageUrl(save.getImageUrl());
		responseDto.setActive(save.getActive());
		responseDto.setUnitsStock(save.getUnitsStock());
	    responseDto.setDateCreated(save.getDateCreated());
	    responseDto.setCategoryId(save.getCategory().getCategoryid());
	    responseDto.setCategoryName(save.getCategory().getCategoryDescription());
		return responseDto;
	}
	@Override
	public List<ProductResponseDto> getAllProducts() {
		List<productEntity> all = productRepository.findAll();
		if(all.isEmpty())
		{
			throw new RuntimeException("doesnot contains any data");
		}
		List<ProductResponseDto>responses=new ArrayList<>();
		for(productEntity product:all)
		{
			ProductResponseDto dto=new ProductResponseDto();
			dto.setProductId(product.getProductId());
			dto.setName(product.getName());
			dto.setTitle(product.getTitle());
			dto.setDescription(product.getDescription());
			dto.setActive(product.getActive());
			if(product.getCategory()!=null)
			{
				dto.setCategoryId(product.getCategory().getCategoryid());
				dto.setCategoryName(product.getCategory().getCategoryDescription());
				
			}
			responses.add(dto);
		}
		return responses;
	}
	@Override
	public List<ProductResponseDto>getAllProductsByCategoryId(Integer categoryId)
	{
		List<productEntity> byCategoryCategoryId = productRepository.findByCategoryCategoryId(categoryId);
		List<ProductResponseDto>responses=new ArrayList<>();
		for(productEntity product:byCategoryCategoryId)
		{
			ProductResponseDto dto=new ProductResponseDto();
			dto.setProductId(product.getProductId());
			dto.setName(product.getName());
			dto.setTitle(product.getTitle());
			dto.setDescription(product.getDescription());
			dto.setUnitprice(product.getUnitprice());
			dto.setUnitsStock(product.getUnitsStock());
			dto.setActive(product.getActive());
			if(product.getCategory()!=null)
			{
				dto.setCategoryId(product.getCategory().getCategoryid());
				dto.setCategoryName(product.getCategory().getCategoryDescription());
				
			}
			responses.add(dto);
			
			
		}
		return responses;
	}
	@Override
	public ProductResponseDto getProductbyId(Integer productId)
	{
		 productEntity orElseThrow = productRepository.findById(productId).orElseThrow(()->new RuntimeException("product not found with id:"+productId));
		 ProductResponseDto dto=new ProductResponseDto();
		 dto.setProductId(orElseThrow.getProductId());
		 dto.setName(orElseThrow.getName());
		 dto.setTitle(orElseThrow.getTitle());
		 dto.setDescription(orElseThrow.getDescription());
		 dto.setUnitprice(orElseThrow.getUnitprice());
		 dto.setUnitsStock(orElseThrow.getUnitsStock());
		 dto.setActive(orElseThrow.getActive());
		 dto.setImageUrl(orElseThrow.getImageUrl());
		 if(orElseThrow.getCategory()!=null)
		 {
			 dto.setCategoryId(orElseThrow.getCategory().getCategoryid());
			 dto.setCategoryName(orElseThrow.getCategory().getCategoryDescription());
		 }
		 return dto;
	}
	
}

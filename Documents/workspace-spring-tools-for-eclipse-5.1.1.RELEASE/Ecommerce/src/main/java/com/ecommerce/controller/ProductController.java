package com.ecommerce.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.model.ProductRequestDto;
import com.ecommerce.model.ProductResponseDto;
import com.ecommerce.model.ResponseMessage;
import com.ecommerce.service.ProductService;
import com.ecommerce.utility.Constants;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
public class ProductController {
	@Autowired
private ProductService productservice;
	@PostMapping("/pro")
	 public ResponseEntity<ResponseMessage> createProduct(@RequestParam("categoryId") Integer categoryId,
             @RequestParam("product") String productDtoJson,
             @RequestParam("productImage") MultipartFile productImage) throws Exception {
		 ObjectMapper objectMapper=new ObjectMapper();
		 ProductRequestDto dto=objectMapper.readValue(productDtoJson, ProductRequestDto.class);
		 ProductResponseDto product = productservice.createProduct(categoryId, dto, productImage);
		 return ResponseEntity.status(HttpURLConnection.HTTP_CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED,Constants.SUCESS,"product inserted successfully",product));

	 }
	@GetMapping("/productss")
	public ResponseEntity<ResponseMessage>getAllProducts()
	{
		List<ProductResponseDto> allProducts = productservice.getAllProducts();
		return ResponseEntity.status(HttpURLConnection.HTTP_OK)
				.body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCESS,"Products fetched successfully",allProducts));
	}
}

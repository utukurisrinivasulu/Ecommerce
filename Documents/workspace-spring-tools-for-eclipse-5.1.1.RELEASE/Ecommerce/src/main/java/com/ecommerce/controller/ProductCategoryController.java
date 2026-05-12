package com.ecommerce.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.model.ProductCategoryRequestDto;
import com.ecommerce.model.ProductCategoryResponseDto;
import com.ecommerce.model.ResponseMessage;
import com.ecommerce.service.ProductCategoryService;
import com.ecommerce.utility.Constants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name="ProductCategoryController",description="Create,Read,Update and Delete Product Categories")
public class ProductCategoryController {
	@Autowired
	private ProductCategoryService service;
	@PostMapping("/create2")
	@Operation(summary="create Product Category",description="create a new product category")
	@ApiResponses({
		@ApiResponse(responseCode="201",description="category created successfully"),
		@ApiResponse(responseCode="400",description="Invalid input data"),
		@ApiResponse(responseCode="500",description="Internal server error")
	})
	public ResponseEntity<ResponseMessage>createCategory(@RequestBody ProductCategoryRequestDto requestDto)
	{
		ProductCategoryResponseDto category = service.createCategory(requestDto);
		return ResponseEntity.status(HttpURLConnection.HTTP_CREATED)
				.body(new ResponseMessage(HttpURLConnection.HTTP_CREATED,Constants.SUCESS,"Category created successfully",category));
	}
	@GetMapping("/getAlls")
	@Operation(summary="Get All Categories",description="Fetch all product categories")
	@ApiResponses({
		@ApiResponse(responseCode="200",description="Categories fetched successfully"),
		@ApiResponse(responseCode="404",description="no categories found")
	})
	public ResponseEntity<ResponseMessage>getAllCategories()
	{
		List<ProductCategoryResponseDto> allCategories = service.getAllCategories();
		return ResponseEntity.status(HttpURLConnection.HTTP_OK)
				.body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCESS,"Categories Fetched successfully",allCategories));
	}
	@GetMapping("/getbyids/{id}")
	@Operation(summary="Get Category By id",description="Fetch Product category using category id")
	@ApiResponses({
		@ApiResponse(responseCode="200",description="Category fetched successfully"),
		@ApiResponse(responseCode="404",description="Category not found")
	})
	public ResponseEntity<ResponseMessage>getCategoryById(@PathVariable Integer id)
	{
		ProductCategoryResponseDto categoryById = service.getCategoryById(id);
		return ResponseEntity.status(HttpURLConnection.HTTP_OK)
				.body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCESS,"Category fetched successfully",categoryById));
	}
	@GetMapping("/getbyname/{categoryDescription}")
	public ResponseEntity<ResponseMessage>getCategoryByName(@PathVariable String categoryDescription)
	{
		ProductCategoryResponseDto categoryByName = service.getCategoryByName(categoryDescription);
		return ResponseEntity.status(HttpURLConnection.HTTP_OK).body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCESS,"category fetched successfully",categoryByName));
	}
	@DeleteMapping("/deletes/{id}")
	@Operation(summary="Delete Product Category",description="Delete product category using category id")
	@ApiResponses({
		@ApiResponse(responseCode="200",description="Category deleted successfully"),
		@ApiResponse(responseCode="404",description="Category not found")
	})
	public ResponseEntity<ResponseMessage>deleteCategory(@PathVariable Integer id)
	{
		String deleteCategory = service.deleteCategory(id);
		return ResponseEntity.status(HttpURLConnection.HTTP_OK)
				.body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constants.SUCESS,deleteCategory));
	}

}

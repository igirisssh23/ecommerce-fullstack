package com.learn.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.learn.dto.request.CategoryRequest;
import com.learn.dto.response.CategoryResponse;
import com.learn.service.CategoryService;

import jakarta.validation.Valid;

@RestController
public class CategoryController {
	
	
	private final CategoryService categoryService;
	
	public CategoryController(CategoryService categoryService) {
		this.categoryService=categoryService;
		
	}
	
	@GetMapping("api/v1/categories")
	public ResponseEntity< List<CategoryResponse>> getAllCategories() {
		
		List<CategoryResponse> list=categoryService.getAllCategories();
		
		return ResponseEntity.status(HttpStatus.OK).body(list);
		
		
	}
	
	@PostMapping("api/v1/create")
	public ResponseEntity<CategoryResponse > createCategory(@Valid @RequestBody CategoryRequest categoryRequest) {
		
		  CategoryResponse response=categoryService.createCategory(categoryRequest);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
		
	}
	

}

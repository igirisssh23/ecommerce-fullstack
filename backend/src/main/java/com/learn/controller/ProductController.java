package com.learn.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.learn.dto.request.ProductRequest;
import com.learn.dto.response.ProductResponse;
import com.learn.service.ProductService;

import jakarta.validation.Valid;

@RestController
public class ProductController {
	
	private final ProductService productService;
	
	public ProductController(ProductService productService) {
		this.productService=productService;
	}
	
	@PostMapping("/api/v1/products")
	public ResponseEntity<ProductResponse> createProduct(@Valid@RequestBody ProductRequest request){
		ProductResponse response=productService.createProduct(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

}

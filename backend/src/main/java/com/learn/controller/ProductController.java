package com.learn.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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

	@GetMapping("/api/v1/products/{id}")
	public ResponseEntity<ProductResponse> getProductById(@PathVariable long id){
	ProductResponse response	=productService.getProductById(id);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping("/api/v1/products")
	public ResponseEntity<List<ProductResponse>> getAllProducts() {

		List<ProductResponse> list = productService.getAllProducts();

		return ResponseEntity.status(HttpStatus.OK).body(list);

	}
	
	@PutMapping("/api/v1/products/{id}")
	public ResponseEntity<ProductResponse> updateProduct(
	        @PathVariable long id,
	        @Valid @RequestBody ProductRequest request) {

	    return ResponseEntity.ok(productService.updateProduct(id, request));
	}
	
	@DeleteMapping("/api/v1/products/{id}")
	public ResponseEntity<Void> deleteProduct(@PathVariable long id) {

	    productService.deleteProduct(id);

	    return ResponseEntity.noContent().build();
	}
	
	
}

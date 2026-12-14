package com.learn.service;

import org.springframework.stereotype.Service;

import com.learn.dto.request.ProductRequest;
import com.learn.dto.response.ProductResponse;
import com.learn.entity.Category;
import com.learn.entity.Product;
import com.learn.exception.ResourceNotFoundException;
import com.learn.repository.CategoryRepository;
import com.learn.repository.ProductRepository;

@Service
public class ProductService {

	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;

	public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
		this.productRepository = productRepository;
		this.categoryRepository = categoryRepository;
	}

	public ProductResponse createProduct(ProductRequest request) {

		Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow(
				() -> new ResourceNotFoundException("Category with this " + request.getCategoryId() + " not found"));

		Product product = new Product();
		product.setActive(true);
		product.setCategory(category);
		product.setDescription(request.getDescription());
		product.setImageUrl(request.getImageUrl());
		product.setName(request.getName());
		product.setPrice(request.getPrice());
		product.setStockQuantity(request.getStockQuantity());

		Product savedProduct = productRepository.save(product);

		return toResponse(savedProduct);
	}

	public ProductResponse toResponse(Product product) {
		return new ProductResponse(product.getId(), product.getName(), product.getDescription(), product.getImageUrl(),
				product.getCategory().getId(), product.getCategory().getName(), product.getPrice(),
				product.getStockQuantity(), product.isActive());

	}

}

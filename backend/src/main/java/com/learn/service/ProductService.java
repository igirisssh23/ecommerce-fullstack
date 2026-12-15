package com.learn.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

	// CREATE PRODUCT
	@Transactional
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

	// GET PRODUCT BY ID
	@Transactional(readOnly = true)
	public ProductResponse getProductById(Long id) {
		Product product = getActiveProduct(id);

		return toResponse(product);

	}

	// GET ALL PRODUCTS(ACTIVE ONLY)
	@Transactional(readOnly = true)
	public List<ProductResponse> getAllProducts() {

		List<Product> list = productRepository.findAllByActiveTrue();

		return list.stream().map(c -> toResponse(c)).toList();
	}

	// UPDATE PRODUCT
	@Transactional
	public ProductResponse updateProduct(long id, ProductRequest request) {

		Product product = getActiveProduct(id);

		if (!product.getCategory().getId().equals(request.getCategoryId())) {

			Category category = categoryRepository.findById(request.getCategoryId())
					.orElseThrow(() -> new ResourceNotFoundException("Category not found"));

			product.setCategory(category);
		}

		product.setName(request.getName());
		product.setDescription(request.getDescription());
		product.setImageUrl(request.getImageUrl());
		product.setPrice(request.getPrice());
		product.setStockQuantity(request.getStockQuantity());

		return toResponse(product);
	}

	// DELETE PRODUCT
	@Transactional
	public void deleteProduct(long id) {

		Product product = getActiveProduct(id);

		product.setActive(false);

	}

	private Product getActiveProduct(long id) {

		return productRepository.findByIdAndActiveTrue(id)
				.orElseThrow(() -> new ResourceNotFoundException("Product with id: " + id + " not found or inactive"));
	}

	private ProductResponse toResponse(Product product) {
		return new ProductResponse(product.getId(), product.getName(), product.getDescription(), product.getImageUrl(),
				product.getCategory().getId(), product.getCategory().getName(), product.getPrice(),
				product.getStockQuantity(), product.isActive());

	}

}

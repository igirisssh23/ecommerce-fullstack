package com.learn.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.learn.dto.request.CategoryRequest;
import com.learn.dto.response.CategoryResponse;
import com.learn.entity.Category;
import com.learn.exception.DuplicateResourceException;
import com.learn.exception.ResourceInUseException;
import com.learn.exception.ResourceNotFoundException;
import com.learn.repository.CategoryRepository;
import com.learn.repository.ProductRepository;

@Service
public class CategoryService {

	private final CategoryRepository categoryRepository;
	private final ProductRepository productRepository;

	public CategoryService(CategoryRepository categoryRepository,ProductRepository productRepository) {
		this.categoryRepository = categoryRepository;
		this.productRepository = productRepository;
	}
	

	// CREATE CATEGORY
	public CategoryResponse createCategory(CategoryRequest request) {

		if (categoryRepository.existsByName(request.getName())) {
			throw new DuplicateResourceException("Category already exists: " + request.getName());
		}

		Category category = new Category();

		category.setName(request.getName());
		category.setDescription(request.getDescription());

		Category savedCategory = categoryRepository.save(category);

		return toResponse(savedCategory);
	}

	// GET ALL CATEGORY
	public List<CategoryResponse> getAllCategories() {

		List<Category> list = categoryRepository.findAll();
		return list.stream().map(category -> toResponse(category)).toList();
	}

	// FIND CATEGORY BY ID
	public CategoryResponse findCategoryById(long id) {

		Category category = categoryRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Category with " + id + " not found"));

		return toResponse(category);
	}

	private CategoryResponse toResponse(Category category) {
		return new CategoryResponse(category.getId(), category.getName(), category.getDescription());
	}

	// UPDATE CATEGORY
	public CategoryResponse updateCategory(long id, CategoryRequest request) {

		Category category = categoryRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Category with " + id + " not found"));

		if (categoryRepository.existsByNameAndIdNot(request.getName(), category.getId())) {
			throw new DuplicateResourceException("Category already Exists");
		}
		category.setName(request.getName());
		category.setDescription(request.getDescription());

		categoryRepository.save(category);
		return toResponse(category);
	}

	public void deleteCategory(long id) {

		Category category = categoryRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Category with " + id + " not found"));
		
		  if (productRepository.existsByCategoryId(id)) {
		        throw new ResourceInUseException(
		                "Category cannot be deleted because products are using it");
		    }
		categoryRepository.delete(category);

	}

}

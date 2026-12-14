package com.learn.service;

import java.util.DuplicateFormatFlagsException;
import java.util.List;

import org.springframework.stereotype.Service;

import com.learn.dto.request.CategoryRequest;
import com.learn.dto.response.CategoryResponse;
import com.learn.entity.Category;
import com.learn.exception.DuplicateResourceException;
import com.learn.repository.CategoryRepository;

@Service
public class CategoryService {
	
	private final CategoryRepository categoryRepository ;
	
	public CategoryService(CategoryRepository categoryRepository) {
		this.categoryRepository=categoryRepository;
	}
	
	//CREATE CATEGORY
	public CategoryResponse createCategory(CategoryRequest request) {
	
		if(categoryRepository.existsByName(request.getName())) {
			throw new DuplicateResourceException("Category already exists: "+request.getName());
		}
		Category category = new Category();
		category.setName(request.getName());
		category.setDescription(request.getDescription());
		
		Category savedCategory=categoryRepository.save(category);
		return new CategoryResponse(savedCategory.getId(),savedCategory.getName(),savedCategory.getDescription());
	}
	
	//GET ALL CATEGORY
	public List<CategoryResponse> getAllCategories() {
		
		List<Category> list=categoryRepository.findAll();
		return list.stream().map(c -> new CategoryResponse(
				c.getId(),
				c.getName(),
				c.getDescription()) )
				.toList();
	}

}

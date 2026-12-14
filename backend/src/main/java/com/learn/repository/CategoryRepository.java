package com.learn.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{

	boolean existsByName(String name);

	boolean existsByNameAndIdNot(String name,long id);
	
	
	

}

package com.learn.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learn.entity.Product;
@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{

	boolean existsByCategoryId(long id);

	@EntityGraph(attributePaths = "category")
	Optional<Product> findByIdAndActiveTrue(Long id);

	@EntityGraph(attributePaths = "category")
	List<Product> findAllByActiveTrue();

}

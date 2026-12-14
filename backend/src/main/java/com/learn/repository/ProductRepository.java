package com.learn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learn.entity.Product;
@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{

	boolean existsByCategoryId(long id);

}

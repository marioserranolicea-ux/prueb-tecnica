package com.example.product.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.example.product.dao.Product;

public interface ProductRepository extends MongoRepository<Product, String>{

	@Query("{ '$or': [ { 'title': { $regex: ?0, $options: 'i' } }, { 'description': { $regex: ?0, $options: 'i' } } ] }")
    List<Product> findByTitleOrDescription(String keyword);
	
}

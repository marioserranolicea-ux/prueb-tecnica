package com.example.product.service;

import java.util.List;

import com.example.product.dto.ProductResponse;

public interface ProductService {

	List<ProductResponse> searchProducts(String query);

}

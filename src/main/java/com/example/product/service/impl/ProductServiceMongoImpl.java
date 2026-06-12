package com.example.product.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.product.dao.InventoryStatus;
import com.example.product.dto.ProductResponse;
import com.example.product.feign.InventoryClient;
import com.example.product.feign.model.Inventory;
import com.example.product.repository.ProductRepository;
import com.example.product.service.ProductMapper;
import com.example.product.service.ProductService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Service
public class ProductServiceMongoImpl implements ProductService {

	private final ProductRepository productRepository;
	private final InventoryClient inventoryClient;
	private final ProductMapper productMapper;

	@Autowired
	public ProductServiceMongoImpl(ProductRepository productRepository, InventoryClient inventoryClient,
			ProductMapper productMapper) {
		this.productRepository = productRepository;
		this.inventoryClient = inventoryClient;
		this.productMapper = productMapper;
	}

	@Override
	@CircuitBreaker(name = "productClient", fallbackMethod = "fallbackGetProduct")
	@Retry(name = "productClient")
	public List<ProductResponse> searchProducts(String query) {

		return productRepository.findByTitleOrDescription(query).stream().map(productMapper::toDto)
				.peek(productResponse -> {
					Inventory inventory = inventoryClient.getInventory(productResponse.getId());
					productResponse.setStock(inventory.getStock());
					productResponse.setInventoryStatus(
							productResponse.getStock() > 0 ? InventoryStatus.IN_STOCK : InventoryStatus.OUT_OF_STOCK);
				}).toList();

	}

	public ProductResponse fallbackGetProduct(String id, Throwable t) {
		return new ProductResponse(id, "N/A", "Servicio no disponible", BigDecimal.ZERO, null,
				InventoryStatus.UNAVAILABLE);
	}
}

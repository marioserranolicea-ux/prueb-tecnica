package com.example.product.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.product.feign.model.Inventory;

@FeignClient(name = "inventory-service", url = "http://localhost:8081")
public interface InventoryClient {

	@GetMapping(path = "/api/v1/inventory/{productId}")
	Inventory getInventory(@PathVariable("productId") String productId);
	
}

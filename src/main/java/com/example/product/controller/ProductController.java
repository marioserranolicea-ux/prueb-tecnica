package com.example.product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.product.dto.ProductResponse;
import com.example.product.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

	private final ProductService productService;

	@Autowired
	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@Operation(
	        summary = "Buscar productos",
	        description = "Devuelve una lista de productos que coinciden con el texto de búsqueda en título o descripción."
	    )
	    @ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "Lista de productos encontrada"),
	        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
	    })
	@GetMapping("/search")
	public ResponseEntity<List<ProductResponse>> getProducts(
			@Parameter(description = "Texto de búsqueda", example = "iPhone")
			@RequestParam("query") String query) {
		return ResponseEntity.ok(productService.searchProducts(query));

	}

}

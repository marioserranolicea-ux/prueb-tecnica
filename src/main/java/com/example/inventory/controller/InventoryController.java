package com.example.inventory.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.inventory.dao.Inventory;
import com.example.inventory.exception.ErrorDetail;
import com.example.inventory.service.impl.InventoryFileServiceImpl;
import com.google.gson.JsonSyntaxException;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {

	private final InventoryFileServiceImpl inventoryFileService;

	@Autowired
	public InventoryController(InventoryFileServiceImpl inventoryFileService) {
		this.inventoryFileService = inventoryFileService;
	}

	@Operation(
	        summary = "Obtener inventario por ID de producto",
	        description = "Devuelve el inventario asociado a un producto específico."
	    )
	    @ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "Inventario encontrado"),
	        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
	    })
	@GetMapping(path = "{productId}")
	public ResponseEntity<Inventory> getInventory(@Parameter(description = "Identificador único del producto", example = "EXT-001")
	@PathVariable("productId") String productId)
			throws JsonSyntaxException, ErrorDetail, IOException {
		return ResponseEntity.ok(this.inventoryFileService.obtainInvetory(productId));
	}

}

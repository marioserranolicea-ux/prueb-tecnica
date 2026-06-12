package com.example.inventory.service;

import java.io.IOException;

import com.example.inventory.dao.Inventory;
import com.example.inventory.exception.ErrorDetail;
import com.google.gson.JsonSyntaxException;

public interface InventoryService {

	Inventory obtainInvetory(String productId) throws JsonSyntaxException, ErrorDetail, IOException;
	
}

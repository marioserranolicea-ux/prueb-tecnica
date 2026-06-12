package com.example.inventory.service.impl;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.inventory.dao.Inventory;
import com.example.inventory.exception.ErrorDetail;
import com.example.inventory.service.InventoryService;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;

@Service
public class InventoryFileServiceImpl implements InventoryService {

	private static final String PATH_JSON_FILE = "invetory_input.json";

	private final Gson gson;

	@Autowired
	public InventoryFileServiceImpl(Gson gson) {
		this.gson = gson;
	}

	@Override
	public Inventory obtainInvetory(String productId) throws JsonSyntaxException, ErrorDetail, IOException {

		Type listType = new TypeToken<List<Inventory>>() {
		}.getType();
		List<Inventory> inventories = this.gson.fromJson(readFile(), listType);

		return inventories.stream().filter(inventory -> inventory.getProductId().equals(productId)).findFirst()
				.orElseThrow();
	}

	private String readFile() throws ErrorDetail, IOException {

		StringBuilder fileString = new StringBuilder();

		try (InputStream inputStream = InventoryFileServiceImpl.class.getClassLoader()
				.getResourceAsStream(PATH_JSON_FILE)) {

			if (inputStream == null) {
				System.err.println("No se encontró el archivo: " + PATH_JSON_FILE);
				throw new ErrorDetail("INTERNAL ERROR SYSTEM NOT FOUND");
			}

			// Leer el archivo usando BufferedReader (eficiente para texto)
			try (BufferedReader br = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
				String linea;

				while ((linea = br.readLine()) != null) {
					fileString.append(linea);
				}

				return fileString.toString();

			} catch (IOException e) {
				throw new ErrorDetail("INTERNAL ERROR SYSTEM " + e.getMessage());
			}
		}
	}

}

package com.example.product.service;

import java.math.BigDecimal;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.product.dao.Product;
import com.example.product.dto.ProductResponse;

@Mapper(componentModel = "spring")
public interface ProductMapper {

	@Mapping(source = "title", target = "name")
    @Mapping(source = "price", target = "price")
    @Mapping(target = "stock", ignore = true)
    @Mapping(target = "inventoryStatus", ignore = true)
	ProductResponse toDto(Product product);

	List<ProductResponse> toDtoList(List<Product> products);
	
	 default BigDecimal map(String price) {
	        return price != null ? new BigDecimal(price) : null;
	    }
}

package com.ecommerce.demo.mapper;

import com.ecommerce.demo.dto.ProductRequestDTO;
import com.ecommerce.demo.dto.ProductResponseDTO;
import com.ecommerce.demo.entity.Product;

public class ProductMapper {

    public static Product toEntity(ProductRequestDTO dto) {

        Product product = new Product();

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());

        return product;
    }

    public static ProductResponseDTO toResponseDTO(Product product) {

        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantity(),
                product.getCategory() != null
                        ? product.getCategory().getId() : null,
                product.getCategory() != null
                        ? product.getCategory().getName() : null
        );
    }
}
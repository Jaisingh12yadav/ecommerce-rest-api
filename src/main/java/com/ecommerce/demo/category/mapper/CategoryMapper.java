package com.ecommerce.demo.category.mapper;

import com.ecommerce.demo.category.dto.CategoryRequestDTO;
import com.ecommerce.demo.category.dto.CategoryResponseDTO;
import com.ecommerce.demo.category.entity.Category;

public class CategoryMapper {

    public static Category toEntity(CategoryRequestDTO dto) {

        Category category = new Category();

        category.setName(dto.getName());
        category.setDescription(dto.getDescription());

        return category;
    }

    public static CategoryResponseDTO toResponseDTO(Category category) {

        return new CategoryResponseDTO(
                category.getId(),
                category.getName(),
                category.getDescription()
        );
    }
}
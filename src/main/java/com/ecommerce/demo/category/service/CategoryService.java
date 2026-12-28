package com.ecommerce.demo.category.service;

import com.ecommerce.demo.category.dto.CategoryRequestDTO;
import com.ecommerce.demo.category.dto.CategoryResponseDTO;
import com.ecommerce.demo.category.entity.Category;
import com.ecommerce.demo.category.mapper.CategoryMapper;
import com.ecommerce.demo.category.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public CategoryResponseDTO addCategory(CategoryRequestDTO requestDTO) {

        if (categoryRepository.existsByName(requestDTO.getName())) {
            throw new RuntimeException("Category already exists");
        }

        Category category = CategoryMapper.toEntity(requestDTO);

        Category savedCategory = categoryRepository.save(category);

        return CategoryMapper.toResponseDTO(savedCategory);
    }

    public List<CategoryResponseDTO> getAllCategories() {

        return categoryRepository.findAll()
                .stream()
                .map(CategoryMapper::toResponseDTO)
                .toList();
    }

    public CategoryResponseDTO getCategoryById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Category not found with id: " + id));

        return CategoryMapper.toResponseDTO(category);
    }

    public CategoryResponseDTO updateCategory(
            Long id, CategoryRequestDTO requestDTO) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Category not found with id: " + id));

        category.setName(requestDTO.getName());
        category.setDescription(requestDTO.getDescription());

        Category updatedCategory = categoryRepository.save(category);

        return CategoryMapper.toResponseDTO(updatedCategory);
    }

    public void deleteCategory(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Category not found with id: " + id));

        categoryRepository.delete(category);
    }
}
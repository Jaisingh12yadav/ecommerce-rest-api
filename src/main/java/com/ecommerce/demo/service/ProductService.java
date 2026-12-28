package com.ecommerce.demo.service;

import com.ecommerce.demo.category.entity.Category;
import com.ecommerce.demo.category.repository.CategoryRepository;
import com.ecommerce.demo.dto.ProductRequestDTO;
import com.ecommerce.demo.dto.ProductResponseDTO;
import com.ecommerce.demo.entity.Product;
import com.ecommerce.demo.exception.ProductNotFoundException;
import com.ecommerce.demo.mapper.ProductMapper;
import com.ecommerce.demo.repository.ProductRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository,
                          CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    private Category getCategory(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Category not found with id: " + categoryId));
    }

    public ProductResponseDTO addProduct(ProductRequestDTO requestDTO) {

        Product product = ProductMapper.toEntity(requestDTO);

        Category category = getCategory(requestDTO.getCategoryId());
        product.setCategory(category);

        Product savedProduct = productRepository.save(product);

        return ProductMapper.toResponseDTO(savedProduct);
    }

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductResponseDTO getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: " + id));

        return ProductMapper.toResponseDTO(product);
    }

    public ProductResponseDTO updateProduct(
            Long id, ProductRequestDTO requestDTO) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: " + id));

        Category category = getCategory(requestDTO.getCategoryId());

        product.setName(requestDTO.getName());
        product.setDescription(requestDTO.getDescription());
        product.setPrice(requestDTO.getPrice());
        product.setQuantity(requestDTO.getQuantity());
        product.setCategory(category);

        Product updatedProduct = productRepository.save(product);

        return ProductMapper.toResponseDTO(updatedProduct);
    }

    public void deleteProduct(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: " + id));

        productRepository.delete(product);
    }
}
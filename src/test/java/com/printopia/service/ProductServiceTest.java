package com.printopia.service;

import com.printopia.dto.ProductDTO;
import com.printopia.model.Product;
import com.printopia.model.enums.Category;
import com.printopia.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllProducts() {
        Product p = Product.builder().id(1L).title("Test Art").category(Category.ORIGINAL).build();
        Page<Product> page = new PageImpl<>(List.of(p));
        when(productRepository.findAll(any(Pageable.class))).thenReturn(page);

        Page<ProductDTO> result = productService.getAllProducts(PageRequest.of(0, 10));
        assertEquals(1, result.getTotalElements());
        assertEquals("Test Art", result.getContent().get(0).getTitle());
    }

    @Test
    void testGetProductByIdSuccess() {
        Product p = Product.builder().id(1L).title("Test Art").build();
        when(productRepository.findById(1L)).thenReturn(Optional.of(p));

        ProductDTO result = productService.getProductById(1L);
        assertEquals("Test Art", result.getTitle());
    }

    @Test
    void testGetProductByIdNotFound() {
        when(productRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> productService.getProductById(1L));
    }

    @Test
    void testCreateProduct() {
        ProductDTO dto = ProductDTO.builder().title("New Art").price(new BigDecimal("100")).build();
        Product savedProduct = Product.builder().id(2L).title("New Art").price(new BigDecimal("100")).build();
        
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        ProductDTO result = productService.createProduct(dto);
        assertEquals("New Art", result.getTitle());
        assertEquals(2L, result.getId());
    }
}

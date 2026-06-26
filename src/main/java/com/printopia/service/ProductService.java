package com.printopia.service;

import com.printopia.dto.ProductDTO;
import com.printopia.model.Product;
import com.printopia.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Page<ProductDTO> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable).map(this::mapToDTO);
    }

    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return mapToDTO(product);
    }

    public ProductDTO createProduct(ProductDTO productDTO) {
        Product product = Product.builder()
                .title(productDTO.getTitle())
                .artist(productDTO.getArtist())
                .category(productDTO.getCategory())
                .price(productDTO.getPrice())
                .currency(productDTO.getCurrency())
                .inStock(productDTO.isInStock())
                .description(productDTO.getDescription())
                .medium(productDTO.getMedium())
                .dimensions(productDTO.getDimensions())
                .cloudinaryImageUrls(productDTO.getImageUrls())
                .build();

        Product savedProduct = productRepository.save(product);
        return mapToDTO(savedProduct);
    }

    private ProductDTO mapToDTO(Product product) {
        return ProductDTO.builder()
                .id(product.getId())
                .title(product.getTitle())
                .artist(product.getArtist())
                .category(product.getCategory())
                .price(product.getPrice())
                .currency(product.getCurrency())
                .inStock(product.isInStock())
                .description(product.getDescription())
                .medium(product.getMedium())
                .dimensions(product.getDimensions())
                .imageUrls(product.getCloudinaryImageUrls()) // Note: the controller might optimize these using CloudinaryService
                .build();
    }
}

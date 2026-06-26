package com.printopia.dto;

import com.printopia.model.enums.Category;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    private Long id;
    private String title;
    private String artist;
    private Category category;
    private BigDecimal price;
    private String currency;
    private boolean inStock;
    private String description;
    private String medium;
    private String dimensions;
    private List<String> imageUrls;
}

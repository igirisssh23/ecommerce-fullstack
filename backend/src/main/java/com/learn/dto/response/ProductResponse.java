package com.learn.dto.response;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponse {
	    private Long id;
	    private String name;
	    private String description;
	    private String imageUrl;
	    private Long categoryId;
	    private String categoryName;
	    private BigDecimal price;
	    private int stockQuantity;
	    private boolean active;
}

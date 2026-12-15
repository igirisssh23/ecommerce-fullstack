package com.learn.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequest {

	 @NotBlank(message = "Name is required")
	    @Size(max = 255, message = "Name cannot exceed 255 characters")
	    private String name;

	    @Size(max = 2000, message = "Description cannot exceed 2000 characters")
	    private String description;

	    @Size(max = 255, message = "Image URL cannot exceed 255 characters")
	    private String imageUrl;

	    @NotNull(message = "Category is required")
	    private Long categoryId;

	    @NotNull(message = "Price is required")
	    @Positive(message = "Price must be greater than 0")
	    @Digits(integer = 8, fraction = 2, message = "Price allows 8 digits and 2 decimals")
	    private BigDecimal price;

	    @NotNull(message = "Stock quantity is required")
	    @PositiveOrZero(message = "Stock quantity cannot be negative")
	    private Integer stockQuantity;

	   
}

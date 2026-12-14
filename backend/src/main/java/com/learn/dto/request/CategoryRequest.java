package com.learn.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CategoryRequest {

		@NotBlank(message = "Category name is required")
		private String name;

		private String description;
	}



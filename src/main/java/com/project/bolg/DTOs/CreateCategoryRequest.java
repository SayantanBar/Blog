package com.project.bolg.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateCategoryRequest {
    @NotBlank(message = "Category can not be blank")
    @Size(min = 2, max = 40, message = "category name must be between {min} and {max} characters")
    @Pattern(regexp = "^[A-Za-z0-9\\- ]+$", message = "category name only contains letters, number, spaces, hyphens")
    private String name;
}

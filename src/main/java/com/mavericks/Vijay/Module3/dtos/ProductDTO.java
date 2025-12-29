package com.mavericks.Vijay.Module3.dtos;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

    private Long id;

    @NotBlank(message = "SKU cannot be blank")
    @Size(min = 3, max = 30, message = "SKU must be between 3 and 30 characters")
    @Pattern(regexp = "^[a-zA-Z0-9_-]+$", message = "SKU can only contain letters, numbers, underscore and hyphen")
    private String sku;

    @NotBlank(message = "Title cannot be blank")
    @Size(min = 2, max = 100, message = "Title must be between 2 and 100 characters")
    private String title;

    @NotNull(message = "Price cannot be null")
    @DecimalMin(value = "10.00", message = "Price must be greater than 10.00")
    @DecimalMax(value = "9999999.99", message = "Price cannot exceed 9999999.99")
    @Digits(integer = 7, fraction = 2, message = "invalid price format XXXXXXX.YY")
    private BigDecimal price;

    @NotNull(message = "Quantity cannot be null")
    @Min(value = 1, message = "Quantity must be at least 1")
    @Max(value = 10000, message = "Quantity cannot exceed 10000")
    private Integer quantity;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

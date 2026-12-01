package application.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank(message = "El nombre del producto no puede estar vacío")
        @Size(max = 100, message = "El nombre del producto no puede exceder los 100 caracteres")
        String name,

        @NotNull(message = "El precio del producto no puede ser nulo")
        @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor que cero")
        BigDecimal price,

        @NotNull(message = "El stock del producto no puede ser nulo")
        @Min(value = 0, message = "El stock no puede ser negativo")
        Integer stock,

        @NotBlank(message = "La categoría del producto no puede estar vacía")
        @Size(max = 50, message = "La categoría no puede exceder los 50 caracteres")
        String category
) {
}
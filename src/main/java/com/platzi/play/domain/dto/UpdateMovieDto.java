package com.platzi.play.domain.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record UpdateMovieDto(
        @NotBlank(message = "El titulo es obligatorio")
        String title,

        @PastOrPresent(message = "La fecha de lanzamiento debe ser anterior o igual a la fecha actual")
        LocalDate releaseDate,

        @DecimalMin(value = "0.0", message = "El rating no debe ser menor a 0")
        @DecimalMax(value = "5.0", message = "El rating no debe ser mayor a 5")
        BigDecimal rating,

        @NotNull(message = "El estado es obligatorio")
        Boolean status
) {
}

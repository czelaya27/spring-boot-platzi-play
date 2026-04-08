package com.platzi.play.domain.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MovieDto(
        Integer id,

        @NotBlank(message = "El titulo es obligatorio")
        String title,

        @NotNull(message = "La duración es obligatoria")
        @Positive(message = "La duración debe ser mayor a 0")
        Integer duration,

        @PastOrPresent(message = "La fecha de lanzamiento debe ser anterior o igual a la fecha actual")
        LocalDate releaseDate,

        String gender,

        @DecimalMin(value = "0.0", message = "El rating no debe ser menor a 0")
        @DecimalMax(value = "5.0", message = "El rating no debe ser mayor a 5")
        BigDecimal rating,

        Boolean status
) {
}

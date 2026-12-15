package com.repaso.validaciones;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record AddressDTO(
        @NotBlank(message = "La ciudad es obligatoria") String city,
        @Pattern(regexp = "\\d{5}", message = "El código postal debe tener 5 dígitos") String zipCode
) {}

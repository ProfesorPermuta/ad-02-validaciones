package com.repaso.validaciones;

import java.time.LocalDate;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record UserDTO(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 50, message = "El nombre no puede superar los 50 caracteres")
        String name,

        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El email no tiene un formato válido")
        String email,

        @NotNull(message = "La edad es obligatoria")
        @Min(value = 18, message = "Debe ser mayor de edad")
        Integer age,

        @Pattern(regexp = "\\d{9}", message = "El teléfono debe tener 9 dígitos")
        String phone,

        @Past(message = "La fecha de nacimiento debe estar en el pasado")
        LocalDate birthDate,

        String dni,

        @Valid                       // sin esto no se validan los campos de AddressDTO
        @NotNull(message = "La dirección es obligatoria")
        AddressDTO address
) {}

package com.repaso.validaciones;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

/**
 * Repaso 02: validaciones.
 * @Validated en la clase activa las restricciones en @PathVariable / @RequestParam.
 */
@RestController
@Validated
@RequestMapping("/api/users")
public class UserController {

    // @Valid + @RequestBody: valida el DTO con las anotaciones
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDTO create(@Valid @RequestBody UserDTO dto) {
        return dto;
    }

    // @Valid + validación manual con if (reglas que las anotaciones no cubren)
    @PostMapping("/manual")
    @ResponseStatus(HttpStatus.CREATED)
    public UserDTO createManual(@Valid @RequestBody UserDTO dto) {
        Map<String, String> errors = new HashMap<>();

        if (dto.dni() == null || !dto.dni().matches("\\d{8}[A-Za-z]")) {
            errors.put("dni", "DNI no válido");
        }
        if (!errors.isEmpty()) {
            throw new ValidacionException(errors);
        }
        return dto;
    }

    @ExceptionHandler(ValidacionException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleValidacion(ValidacionException ex, HttpServletRequest req) {
        return new ErrorResponse(HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(),
                "Error de validación", req.getRequestURI(), LocalDateTime.now(), ex.errors);
    }

    static class ValidacionException extends RuntimeException {
        final Map<String, String> errors;

        ValidacionException(Map<String, String> errors) {
            this.errors = errors;
        }
    }

    // Validación de parámetros simples (requiere @Validated en la clase)
    @GetMapping("/{id}")
    public String get(@PathVariable @Positive(message = "El id debe ser positivo") Long id) {
        return "Usuario " + id;
    }

    @GetMapping
    public String list(@RequestParam @Min(value = 0, message = "page no puede ser negativo") int page) {
        return "Página " + page;
    }
}

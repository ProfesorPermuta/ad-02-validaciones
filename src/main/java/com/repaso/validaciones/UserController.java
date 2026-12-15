package com.repaso.validaciones;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<UserDTO> create(@Valid @RequestBody UserDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    // @Valid + validación manual con if (reglas que las anotaciones no cubren)
    @PostMapping("/manual")
    public ResponseEntity<?> createManual(@Valid @RequestBody UserDTO dto) {
        Map<String, String> errors = new HashMap<>();

        if (dto.dni() == null || !dto.dni().matches("\\d{8}[A-Za-z]")) {
            errors.put("dni", "DNI no válido");
        }
        if (!errors.isEmpty()) {
            return ResponseEntity.badRequest().body(errors);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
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

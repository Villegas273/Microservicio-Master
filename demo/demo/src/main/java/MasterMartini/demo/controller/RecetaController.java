package MasterMartini.demo.controller;

import MasterMartini.demo.dto.RecetaRequestDto;
import MasterMartini.demo.dto.RecetaResponseDto;
import MasterMartini.demo.service.RecetaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/recetas")
@RequiredArgsConstructor

public class RecetaController {
    private final RecetaService service;
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @GetMapping
    public ResponseEntity<List<RecetaResponseDto>> findAll() {
        logger.info("Ejecutando un findAll de Recetas");
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecetaResponseDto> findById(@PathVariable Long id) {
        try {
            RecetaResponseDto Receta = service.findById(id);
            if (Receta == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(service.findById(id));

        } catch (Exception e ) {
            logger.error(e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<RecetaResponseDto> create(@Valid @RequestBody RecetaRequestDto dto) {
        RecetaResponseDto createdReceta = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdReceta);
    }

    @PutMapping
    public ResponseEntity<RecetaResponseDto> update(@RequestBody RecetaRequestDto dto) {
        RecetaResponseDto response = service.update(dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<RecetaResponseDto> delete(@PathVariable Long id) {

        boolean deleted = service.deleteById(id);

        if (deleted) {
            logger.info("Receta Eliminada");
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

}



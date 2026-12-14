package MasterMartini.demo.controller;

import MasterMartini.demo.dto.RecetaRequestDto;
import MasterMartini.demo.dto.RecetaResponseDto;
import MasterMartini.demo.service.RecetaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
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

        RecetaResponseDto receta = service.findById(id);

        if (receta == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(receta);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<RecetaResponseDto> create(
            @RequestParam String name,
            @RequestParam String descripcion,
            @RequestParam String tiempo,
            @RequestParam MultipartFile imagen
    ) throws IOException {

        RecetaResponseDto createdReceta =
                service.create(name, descripcion, tiempo, imagen);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createdReceta);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<RecetaResponseDto> update(
            @PathVariable Long id,
            @RequestParam String name,
            @RequestParam String descripcion,
            @RequestParam String tiempo,
            @RequestParam(required = false) MultipartFile imagen
    ) throws IOException {

        RecetaResponseDto updatedReceta =
                service.update(id, name, descripcion, tiempo, imagen);

        if (updatedReceta == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedReceta);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        boolean deleted = service.deleteById(id);

        if (deleted) {
            logger.info("Receta eliminada");
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}



package MasterMartini.demo.service;

import MasterMartini.demo.dto.RecetaRequestDto;
import MasterMartini.demo.dto.RecetaResponseDto;
import MasterMartini.demo.model.Receta;
import MasterMartini.demo.repository.RecetaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RecetaServiceImpl implements RecetaService {

    private final RecetaRepository repository;

    private Receta toEntity(RecetaResponseDto dto) {
        return new Receta(
                dto.getId(),
                dto.getName(),
                dto.getDescripcion(),
                dto.getTiempo(),
                dto.getImagen()
        );
    }

    private Receta toEntity(RecetaRequestDto dto) {
        return new Receta(
                dto.getId(),
                dto.getName(),
                dto.getDescripcion(),
                dto.getTiempo(),
                dto.getImagen()
        );
    }

    private RecetaResponseDto toDto(Receta receta) {
        RecetaResponseDto dto = new RecetaResponseDto();
        dto.setId(receta.getId());
        dto.setName(receta.getName());
        dto.setDescripcion(receta.getDescripcion());
        dto.setTiempo(receta.getTiempo());
        dto.setImagen(receta.getImagen());

        return dto;
    }

    @Override
    public RecetaResponseDto findById(Long id) {
        return repository.findById(id).map(this::toDto).orElse(null);
    }

    @Override
    public List<RecetaResponseDto> findAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public RecetaResponseDto create(RecetaRequestDto dto) {
        return toDto(repository.save(toEntity(dto)));
    }


    @Override
    public RecetaResponseDto update(RecetaRequestDto dto) {
        return toDto(repository.save(toEntity(dto)));
    }

    @Override
    public boolean deleteById(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }


    @Override
    public RecetaResponseDto create(
            String name,
            String descripcion,
            String tiempo,
            MultipartFile imagen
    ) throws IOException {

        System.out.println("===== SUBIDA DE IMAGEN =====");

        if (imagen == null || imagen.isEmpty()) {
            throw new IllegalArgumentException("Debes seleccionar una imagen");
        }

        if (imagen.getContentType() == null ||
                !imagen.getContentType().startsWith("image/")) {
            throw new IllegalArgumentException("El archivo debe ser una imagen");
        }

        String extension = "jpg";

        if (imagen.getContentType().equals("image/png")) {
            extension = "png";
        } else if (imagen.getContentType().equals("image/webp")) {
            extension = "webp";
        }

        String nombreArchivo = UUID.randomUUID() + "." + extension;

        Path carpeta = Paths.get("demo/demo/uploads/recetas")
                .toAbsolutePath()
                .normalize();

        Files.createDirectories(carpeta);

        Path destino = carpeta.resolve(nombreArchivo);

        imagen.transferTo(destino);

        System.out.println("Archivo guardado en: " + destino);
        System.out.println("Archivo existe: " + Files.exists(destino));

        Receta receta = new Receta();
        receta.setName(name);
        receta.setDescripcion(descripcion);
        receta.setTiempo(tiempo);
        receta.setImagen("/imagenes/" + nombreArchivo);

        Receta guardada = repository.save(receta);

        return toDto(guardada);
    }
    @Override
    public RecetaResponseDto update(
            Long id,
            String name,
            String descripcion,
            String tiempo,
            MultipartFile imagen
    ) throws IOException {

        Receta receta = repository.findById(id).orElse(null);

        if (receta == null) {
            return null;
        }

        receta.setName(name);
        receta.setDescripcion(descripcion);
        receta.setTiempo(tiempo);


        if (imagen != null && !imagen.isEmpty()) {

            if (imagen.getContentType() == null ||
                    !imagen.getContentType().startsWith("image/")) {
                throw new IllegalArgumentException("El archivo debe ser una imagen");
            }

            String extension = StringUtils.getFilenameExtension(
                    imagen.getOriginalFilename()
            );

            String nombreArchivo = UUID.randomUUID() +
                    (extension != null ? "." + extension : "");

            Path carpeta = Paths.get("uploads/recetas")
                    .toAbsolutePath()
                    .normalize();

            Files.createDirectories(carpeta);

            Path destino = carpeta.resolve(nombreArchivo);

            imagen.transferTo(destino);

            receta.setImagen("/imagenes/" + nombreArchivo);
        }

        Receta actualizada = repository.save(receta);

        return toDto(actualizada);
    }
}

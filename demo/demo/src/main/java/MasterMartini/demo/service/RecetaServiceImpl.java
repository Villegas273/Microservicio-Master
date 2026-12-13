package MasterMartini.demo.service;

import MasterMartini.demo.dto.RecetaRequestDto;
import MasterMartini.demo.dto.RecetaResponseDto;
import MasterMartini.demo.model.Receta;
import MasterMartini.demo.repository.RecetaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecetaServiceImpl implements RecetaService {

    private final RecetaRepository repository;

    private Receta toEntity(RecetaResponseDto dto) {
        return new Receta(
                dto.getId(),
                dto.getName(),
                dto.getDescripcion(),
                dto.getTiempo()
        );
    }

    private Receta toEntity(RecetaRequestDto dto) {
        return new Receta(
                dto.getId(),
                dto.getName(),
                dto.getDescripcion(),
                dto.getTiempo()
        );
    }

    private RecetaResponseDto toDto(Receta receta) {
        RecetaResponseDto dto = new RecetaResponseDto();
        dto.setId(receta.getId());
        dto.setName(receta.getName());
        dto.setDescripcion(receta.getDescripcion());
        dto.setTiempo(receta.getTiempo());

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
}

package MasterMartini.demo.service;

import MasterMartini.demo.dto.RecetaRequestDto;
import MasterMartini.demo.dto.RecetaResponseDto;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface RecetaService {
    RecetaResponseDto findById(Long id);
    List<RecetaResponseDto> findAll();
    RecetaResponseDto create(RecetaRequestDto dto);
    RecetaResponseDto update(RecetaRequestDto dto);
    RecetaResponseDto create(
            String name,
            String descripcion,
            String tiempo,
            MultipartFile imagen
    ) throws IOException;

    RecetaResponseDto update(
            Long id,
            String name,
            String descripcion,
            String tiempo,
            MultipartFile imagen
    ) throws IOException;

    boolean deleteById(Long id);
}
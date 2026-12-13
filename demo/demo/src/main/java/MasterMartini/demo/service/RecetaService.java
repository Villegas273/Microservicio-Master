package MasterMartini.demo.service;

import MasterMartini.demo.dto.RecetaRequestDto;
import MasterMartini.demo.dto.RecetaResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface RecetaService {
    RecetaResponseDto findById(Long id);
    List<RecetaResponseDto> findAll();
    RecetaResponseDto create(RecetaRequestDto dto);
    RecetaResponseDto update(RecetaRequestDto dto);
    boolean deleteById(Long id);
}
package MasterMartini.demo.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class RecetaResponseDto {

    public RecetaResponseDto(Long id, String name, String descripcion, String tiempo, String imagen) {
        this.id = id;
        this.name = name;
        this.descripcion = descripcion;
        this.tiempo = tiempo;
        this.imagen = imagen;
    }

    @NotNull
    Long id;
    @NotBlank
    String name;
    @NotBlank
    String descripcion;
    @NotBlank
    String tiempo;
    @NotBlank
    String imagen;
}

package MasterMartini.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "receta")
public class Receta {
    public Receta(Long id, String name, String descripcion, String tiempo, String imagen) {
        this.id = id;
        this.name = name;
        this.descripcion = descripcion;
        this.tiempo = tiempo;
        this.imagen = imagen;
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String name;
    String descripcion;
    String tiempo;
    String imagen;
}

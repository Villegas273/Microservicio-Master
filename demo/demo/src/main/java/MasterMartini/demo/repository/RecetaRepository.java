package MasterMartini.demo.repository;


import MasterMartini.demo.model.Receta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecetaRepository  extends JpaRepository<Receta, Long>{
}
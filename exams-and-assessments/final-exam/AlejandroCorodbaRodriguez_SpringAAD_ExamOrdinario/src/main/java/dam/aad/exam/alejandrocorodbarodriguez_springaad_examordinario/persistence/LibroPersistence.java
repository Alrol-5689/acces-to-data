package dam.aad.exam.alejandrocorodbarodriguez_springaad_examordinario.persistence;

import dam.aad.exam.alejandrocorodbarodriguez_springaad_examordinario.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibroPersistence  extends JpaRepository<Libro, Long> {
    List<Libro> findByAutor(String autor);

    List<Libro> findByNumeroPaginasGreaterThan(int numeroPaginas);
}

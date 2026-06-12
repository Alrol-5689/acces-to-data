package dam.aad.exam.alejandrocorodbarodriguez_springaad_examordinario.service;

import dam.aad.exam.alejandrocorodbarodriguez_springaad_examordinario.model.Libro;
import dam.aad.exam.alejandrocorodbarodriguez_springaad_examordinario.persistence.LibroPersistence;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibrosService {

    private final LibroPersistence libroPersistence;

    public LibrosService(LibroPersistence libroPersistence) {
        this.libroPersistence = libroPersistence;
    }

    public List<Libro> listarTodos() {
        return libroPersistence.findAll();
    }

    public Libro agregar(Libro libro) {
        return libroPersistence.save(libro);
    }

    public List<Libro> obtenerPorAutor(String autor) {
        return libroPersistence.findByAutor(autor);
    }

    public List<Libro> obtenerConMasPaginasQue(int numeroPaginas) {
        return libroPersistence.findByNumeroPaginasGreaterThan(numeroPaginas);
    }

    public void crearPrimerLibro() {
        if (libroPersistence.count() == 0) {
            libroPersistence.save(new Libro(null, "Pepito", "Maria Jose", 200));
        }
    }
}

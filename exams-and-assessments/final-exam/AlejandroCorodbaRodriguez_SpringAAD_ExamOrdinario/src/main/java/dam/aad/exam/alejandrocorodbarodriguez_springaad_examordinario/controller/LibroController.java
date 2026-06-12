package dam.aad.exam.alejandrocorodbarodriguez_springaad_examordinario.controller;

import dam.aad.exam.alejandrocorodbarodriguez_springaad_examordinario.model.Libro;
import dam.aad.exam.alejandrocorodbarodriguez_springaad_examordinario.service.LibrosService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/libros")
public class LibroController {

    private final LibrosService librosService;

    public LibroController(LibrosService librosService) {
        this.librosService = librosService;
    }

    @GetMapping
    public List<Libro> listarTodos() {
        return librosService.listarTodos();
    }

    @PostMapping
    public Libro agregar(@RequestBody Libro libro) {
        return librosService.agregar(libro);
    }

    @GetMapping("/autor")
    public List<Libro> obtenerPorAutor(@RequestParam String autor) {
        return librosService.obtenerPorAutor(autor);
    }

    @GetMapping("/paginas/{numeroPaginas}")
    public List<Libro> obtenerConMasPaginasQue(@PathVariable int numeroPaginas) {
        return librosService.obtenerConMasPaginasQue(numeroPaginas);
    }
}

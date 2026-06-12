package dam.aad.exam.alejandrocorodbarodriguez_springaad_examordinario;

import dam.aad.exam.alejandrocorodbarodriguez_springaad_examordinario.model.Libro;
import dam.aad.exam.alejandrocorodbarodriguez_springaad_examordinario.service.LibrosService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;
import java.util.Scanner;

/*Crea un proyecto spring boot para poder crear un API que gestione una base de datos de
        libros. Para ello, crea una base de datos con las siguientes tablas:
        - Libro: id, titulo, autor, numeroPaginas
Una vez creada la base de datos tendrás que:
        - Crear la entidad mapeada de forma correcta
- Crear el repositorio, servicio y controlador asociado
- Dentro del controlador crear los siguientes endpoints con sus métodos correctos
o Listar todos los libros
o Agregar un libro, pasando por parámetros por body
o Obtener los libros de un autor, pasando el autor por @RequestParam
o Listar todos los libros con mas de 200 páginas, pasando el núemero de páginas por
@PathVariable
Prueba todos los endpoint para verificar que funcionan correctamente*/


@SpringBootApplication
public class AlejandroCorodbaRodriguezSpringAadExamOrdinarioApplication {

    public static void main(String[] args) {
        ApplicationContext context =
            SpringApplication.run(AlejandroCorodbaRodriguezSpringAadExamOrdinarioApplication.class, args);

        Scanner scanner = new Scanner(System.in);
        LibrosService librosService = context.getBean(LibrosService.class);
        librosService.crearPrimerLibro();

        int opcion;
        do {
            System.out.println();
            System.out.println("1. Listar todos los libros");
            System.out.println("2. Agregar un libro");
            System.out.println("3. Obtener libros de un autor");
            System.out.println("4. Listar libros con mas paginas que un numero");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1:
                    mostrarLibros(librosService.listarTodos());
                    break;
                case 2:
                    agregarLibro(scanner, librosService);
                    break;
                case 3:
                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();
                    mostrarLibros(librosService.obtenerPorAutor(autor));
                    break;
                case 4:
                    System.out.print("Numero de paginas: ");
                    int numeroPaginas = Integer.parseInt(scanner.nextLine());
                    mostrarLibros(librosService.obtenerConMasPaginasQue(numeroPaginas));
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        } while (opcion != 0);

        scanner.close();
    }

    private static void agregarLibro(Scanner scanner, LibrosService librosService) {
        System.out.print("Titulo: ");
        String titulo = scanner.nextLine();

        System.out.print("Autor: ");
        String autor = scanner.nextLine();

        System.out.print("Numero de paginas: ");
        int numeroPaginas = Integer.parseInt(scanner.nextLine());

        Libro libro = new Libro(null, titulo, autor, numeroPaginas);
        Libro libroGuardado = librosService.agregar(libro);
        System.out.println("Libro guardado con id " + libroGuardado.getId());
    }

    private static void mostrarLibros(List<Libro> libros) {
        if (libros.isEmpty()) {
            System.out.println("No hay libros.");
            return;
        }

        for (Libro libro : libros) {
            System.out.println(
                    libro.getId() + " - "
                            + libro.getTitulo() + " - "
                            + libro.getAutor() + " - "
                            + libro.getNumeroPaginas() + " paginas"
            );
        }
    }

}

package dam.aad.simulations.empleados;

import dam.aad.simulations.empleados.model.Employe;
import dam.aad.simulations.empleados.service.EmployeService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Scanner;

@SpringBootApplication
public class EmpleadosApplication {

    public static void main(String[] args) {
        ApplicationContext cont = SpringApplication.run(EmpleadosApplication.class, args);
        Scanner scan = new Scanner(System.in);

        EmployeService service = cont.getBean(EmployeService.class);
        service.crearPrimerEmpleado();

        System.out.println("Su email es admin@admin.com y la contraseña es admin");

        if (!login(scan, service)) {
            System.out.println("Login incorrecto");
            return;
        }

        String opcion;
        do {
            System.out.println("1. Listar empleados");
            System.out.println("2. Agregar empleado");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = scan.nextLine();

            switch (opcion) {
                case "1" -> service.findAll().forEach(System.out::println);
                case "2" -> agregarEmpleado(scan, service);
                case "0" -> System.out.println("Fin");
                default -> System.out.println("Opcion no valida");
            }
        } while (!opcion.equals("0"));
    }

    private static boolean login(Scanner scan, EmployeService service) {
        System.out.print("Ingrese su email: ");
        String email = scan.nextLine();
        System.out.print("Ingrese su contraseña: ");
        String password = scan.nextLine();
        return service.login(email, password).isPresent();
    }

    private static void agregarEmpleado(Scanner scan, EmployeService service) {
        Employe employe = new Employe();

        System.out.print("Nombre: ");
        employe.setName(scan.nextLine());
        System.out.print("Apellido: ");
        employe.setLastName(scan.nextLine());
        System.out.print("DNI: ");
        employe.setDni(scan.nextLine());
        System.out.print("Email: ");
        employe.setEmail(scan.nextLine());
        System.out.print("Password: ");
        employe.setPassword(scan.nextLine());

        service.save(employe);
        System.out.println("Empleado guardado");
    }
}

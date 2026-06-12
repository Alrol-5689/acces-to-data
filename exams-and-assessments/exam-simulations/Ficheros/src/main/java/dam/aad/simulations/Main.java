package dam.aad.simulations;

import dam.aad.simulations.service.UserService;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        UserService userService = new UserService();
        Scanner scanner = new Scanner(System.in);

        try  {
            String opcion;
            do {
                System.out.println("1. Crear cuenta");
                System.out.println("2. Login");
                System.out.println("0. Salir");
                System.out.print("Opcion: ");
                opcion = scanner.nextLine();

                switch (opcion) {
                    case "1" -> crearCuenta(scanner, userService);
                    case "2" -> login(scanner, userService);
                    case "0" -> System.out.println("Fin");
                    default -> System.out.println("Opcion no valida");
                }
            } while (!"0".equals(opcion));
        } catch (IOException e) {
            System.out.println("Error leyendo datos por consola");
        }
    }

    private static void crearCuenta(Scanner scanner, UserService userService) throws IOException {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (userService.crearCuenta(nombre, password)) {
            System.out.println("Cuenta creada");
        } else {
            System.out.println("Ese usuario ya existe");
        }
    }

    private static void login(Scanner scanner, UserService userService) throws IOException {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (userService.login(nombre, password)) {
            System.out.println("Login correcto");
        } else {
            System.out.println("Login incorrecto");
        }
    }
}

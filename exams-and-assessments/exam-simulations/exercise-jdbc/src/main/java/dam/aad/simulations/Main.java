package dam.aad.simulations;

import dam.aad.simulations.model.User;
import dam.aad.simulations.service.UserService;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    private static final UserService userService = new UserService();

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String option;

            do {
                System.out.println();
                System.out.println("1. Crear usuario");
                System.out.println("2. Listar usuarios");
                System.out.println("3. Buscar usuario por id");
                System.out.println("4. Actualizar usuario");
                System.out.println("5. Borrar usuario");
                System.out.println("0. Salir");
                System.out.print("Opcion: ");
                option = scanner.nextLine();

                switch (option) {
                    case "1" -> createUser(scanner);
                    case "2" -> userService.listAll();
                    case "3" -> userService.findById(readId(scanner));
                    case "4" -> updateUser(scanner);
                    case "5" -> deleteUser(scanner);
                    case "0" -> System.out.println("Fin");
                    default -> System.out.println("Opcion no valida");
                }
            } while (!"0".equals(option));
        } catch (SQLException e) {
            System.out.println("Error con la base de datos");
            System.out.println(e.getMessage());
        }
    } // main

    private static void createUser(Scanner scanner) throws SQLException {
        User user = readUserData(scanner);
        userService.create(user);
        System.out.println("Usuario creado");
    }

    private static void updateUser(Scanner scanner) throws SQLException {
        long id = readId(scanner);
        User user = readUserData(scanner);
        user.setId(id);

        if (userService.update(user)) {
            System.out.println("Usuario actualizado");
        } else {
            System.out.println("Usuario no encontrado");
        }
    }

    private static void deleteUser(Scanner scanner) throws SQLException {
        long id = readId(scanner);

        if (userService.delete(id)) {
            System.out.println("Usuario borrado");
        } else {
            System.out.println("Usuario no encontrado");
        }
    }

    private static User readUserData(Scanner scanner) {
        System.out.print("Nombre: ");
        String name = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        return new User(name, password);
    }

    private static long readId(Scanner scanner) {
        System.out.print("Id: ");
        return Long.parseLong(scanner.nextLine());
    }
}

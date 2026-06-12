package dam.aad.simulations.service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class UserService {

    private static final Path USERS_FILE = Path.of("src", "main", "resources", "usuarios.txt");

    public UserService() {
        crearFicheroSiNoExiste();
    }

    public boolean crearCuenta(String nombre, String password) throws IOException {
        if (existeUsuario(nombre)) {
            return false;
        }

        try (BufferedWriter writer = Files.newBufferedWriter(
                USERS_FILE, // Ruta del fichero donde se guardan los usuarios.
                StandardCharsets.UTF_8, // Codificacion usada para escribir caracteres.
                StandardOpenOption.CREATE, // Crea el fichero si todavia no existe.
                StandardOpenOption.APPEND // Escribe al final del fichero sin borrar lo anterior.
        )) {
            writer.write(nombre + ";" + AsciiCipher.encrypt(password));
            writer.newLine();
        }

        return true;
    }

    public boolean login(String nombre, String password) throws IOException {
        String encryptedPassword = AsciiCipher.encrypt(password);

        try (BufferedReader reader = Files.newBufferedReader(
                USERS_FILE,
                StandardCharsets.UTF_8
        )) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";", 2);

                if (parts.length == 2 && parts[0].equals(nombre) && parts[1].equals(encryptedPassword)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean existeUsuario(String nombre) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(
                USERS_FILE,
                StandardCharsets.UTF_8
        )) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";", 2);

                if (parts.length > 0 && parts[0].equals(nombre)) {
                    return true;
                }
            }
        }

        return false;
    }

    private void crearFicheroSiNoExiste() {
        try {
            // createDirectories necesita una ruta de carpeta. getParent() obtiene
            // la carpeta que contiene el fichero: src/main/resources.
            Files.createDirectories(USERS_FILE.getParent());

            if (!Files.exists(USERS_FILE)) {
                // createFile crea el fichero final, usuarios.txt. Si le pasamos
                // solo la carpeta, intentaria crear un fichero llamado resources.
                Files.createFile(USERS_FILE);
            }
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo crear usuarios.txt", e);
        }
    }
}

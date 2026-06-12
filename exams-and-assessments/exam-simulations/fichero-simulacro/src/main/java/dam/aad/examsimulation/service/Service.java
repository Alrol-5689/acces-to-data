package dam.aad.examsimulation.service;

import dam.aad.examsimulation.codificador.Codificador;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Service {

    private static final Path RUTA_ARCHIVO = Path.of("src", "main", "resources", "cifrado.txt");

    public Service() {
        crearArchivoSiNoExiste();
    }

    public void mostrarMensajesCodificados(){
        try(BufferedReader reader = Files.newBufferedReader(
                RUTA_ARCHIVO,
                StandardCharsets.UTF_8
        )){
            String linea;
            while((linea = reader.readLine()) != null){
                System.out.println(Codificador.desCodificar(linea));
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: ");
        }
    }

    public boolean guardarMensajeCodificado(String mensajeACodificar) {
        try(BufferedWriter writer = Files.newBufferedWriter(
                RUTA_ARCHIVO,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        )){
            writer.write(Codificador.codificar(mensajeACodificar));
            writer.newLine();
            return true;
        } catch (IOException e){
            System.out.println("Error al guardar el archivo: ");
            return false;
        }
    }

    private void crearArchivoSiNoExiste() {
        if(!Files.exists(RUTA_ARCHIVO)){
            try {
                Files.createFile(RUTA_ARCHIVO);
            }catch (IOException ex) {
                System.out.println("Error al crear el archivo");
            }
        }

    }
}

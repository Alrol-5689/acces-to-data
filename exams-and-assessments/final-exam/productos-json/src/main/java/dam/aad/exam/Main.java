package dam.aad.exam;

import dam.aad.exam.model.Producto;
import dam.aad.exam.model.ProductosResponse;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.URL;

public class Main {
    public static void main(String[] args) {

        ObjectMapper mapper = new ObjectMapper();

        try {
            String stringUrl = "https://dummyjson.com/products";
            URI uri = URI.create(stringUrl);
            URL url = uri.toURL();

            try (var inputStream = url.openStream()) {

                ProductosResponse response = mapper.readValue(inputStream, ProductosResponse.class);

                for (Producto producto : response.getProductos()) {
                    System.out.println(producto); // he montado un buen string
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer los datos");
        }








    }
}
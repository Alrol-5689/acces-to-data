package dam.aad.simulations;

import dam.aad.simulations.model.User;
import dam.aad.simulations.model.UserResponse;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;

public class Main {

    public static void main(String[] args) {

        ObjectMapper mapper = new ObjectMapper();

        try {
            String stringUrl = "https://randomuser.me/api/?results=50";
            URI uri = URI.create(stringUrl);
            URL url = uri.toURL();

            try (var inputStream = url.openStream()) {

                UserResponse response = mapper.readValue(inputStream, UserResponse.class);

                for (User user : response.getResults()) {
                    System.out.println(user);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading from API");
        }
        try {
            String stringUrl = "https://dummyjson.com/products";
            URI uri = URI.create(stringUrl);
            URL url = uri.toURL();

            try (var inputStream = url.openStream()) {

                ProductosResponse response = mapper.readValue(inputStream, ProductosResponse.class);

                for (Producto producto : response.getResults()) {
                    System.out.println(producto);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading from API");
        }
    }

}

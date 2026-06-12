package dam.aad.exam.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Producto {

    private int id;
    private String title;
    private double price;
    private int stock;

    @Override
    public String toString() {
        return String.format(
                "%n%nId: %1$s%n" +
                "Título: %2$s%n" +
                "Precio: %3$.2f€%n" +
                "Stock: %4$d",
                getId(), // 1
                getTitle(), // 2
                getPrice(), // 3
                getStock() //4
        );
    }

}

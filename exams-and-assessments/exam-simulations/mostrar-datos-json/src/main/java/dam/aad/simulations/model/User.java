package dam.aad.simulations.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class User {

    private Name name;
    private Location location;
    private String email;
    private String phone;

    @Override
    public String toString() {
        return System.out.printf(
                "%n%n%1$s%n%2$s%n%3$s número %4$s ( %5$s ) [ %6$s ]%n%7$s%n%8$s",
                getName().getFirst(), // 1
                getName().getLast(), // 2
                getLocation().getStreet().getName(), // 3
                getLocation().getStreet().getNumber(), // 4
                getLocation().getPostcode(), // 5
                getLocation().getCity(), // 6
                getEmail(), // 7
                getPhone() // 8
        ).toString();
    }
}

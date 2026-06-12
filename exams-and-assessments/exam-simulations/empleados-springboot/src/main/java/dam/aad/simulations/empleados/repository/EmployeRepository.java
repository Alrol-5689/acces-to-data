package dam.aad.simulations.empleados.repository;

import dam.aad.simulations.empleados.model.Employe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeRepository extends JpaRepository<Employe, Long> {

    Optional<Employe> findByEmailAndPassword(String email, String password);


}

package dam.aad.simulations.empleados.service;

import dam.aad.simulations.empleados.model.Employe;
import dam.aad.simulations.empleados.repository.EmployeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeService {

    private final EmployeRepository employeRepository;

    public EmployeService(EmployeRepository employeRepository) {
        this.employeRepository = employeRepository;
    }

    public void crearPrimerEmpleado(){
        if (employeRepository.count() == 0) {
            employeRepository.save(new Employe(
                    null,
                    "Admin",
                    "Principal",
                    "00000000A",
                    "admin@admin.com",
                    "admin"));
        }
    }

    public Optional<Employe> login(String email, String password){
        return employeRepository.findByEmailAndPassword(email, password);
    }

    public List<Employe> findAll() {
        return employeRepository.findAll();
    }

    public Employe save(Employe employe) {
        return employeRepository.save(employe);
    }

}

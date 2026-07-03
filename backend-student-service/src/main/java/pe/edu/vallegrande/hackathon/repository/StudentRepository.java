package pe.edu.vallegrande.hackathon.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.vallegrande.hackathon.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByDni(String dni);

    boolean existsByDni(String dni);
}

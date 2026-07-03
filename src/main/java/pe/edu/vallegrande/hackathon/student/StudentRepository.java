package pe.edu.vallegrande.hackathon.student;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByDni(String dni);

    boolean existsByDni(String dni);
}

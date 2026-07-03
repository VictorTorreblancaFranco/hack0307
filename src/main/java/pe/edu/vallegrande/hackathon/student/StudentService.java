package pe.edu.vallegrande.hackathon.student;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class StudentService {

    private static final Logger log = LoggerFactory.getLogger(StudentService.class);

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> findAll() {
        log.info("Invocar listado de estudiantes");
        return repository.findAll().stream()
                .map(StudentResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse findById(Long id) {
        Student student = getStudent(id);
        log.info("Invocar estudiante: dni={}, firstName={}, lastName={}, promotion={}",
                student.getDni(), student.getFirstName(), student.getLastName(), student.getPromotion());
        return StudentResponse.from(student);
    }

    @Transactional
    public StudentResponse create(StudentRequest request) {
        if (repository.existsByDni(request.dni())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un estudiante con DNI " + request.dni());
        }

        Student student = new Student();
        copy(request, student);
        student.setActive(true);
        Student saved = repository.save(student);
        log.info("Registrar estudiante: dni={}, firstName={}, lastName={}, promotion={}",
                saved.getDni(), saved.getFirstName(), saved.getLastName(), saved.getPromotion());
        return StudentResponse.from(saved);
    }

    @Transactional
    public StudentResponse update(Long id, StudentRequest request) {
        Student student = getStudent(id);
        repository.findByDni(request.dni())
                .filter(found -> !found.getId().equals(id))
                .ifPresent(found -> {
                    throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un estudiante con DNI " + request.dni());
                });

        copy(request, student);
        Student updated = repository.save(student);
        log.info("Actualizar estudiante: id={}, dni={}, firstName={}, lastName={}, promotion={}",
                updated.getId(), updated.getDni(), updated.getFirstName(), updated.getLastName(), updated.getPromotion());
        return StudentResponse.from(updated);
    }

    @Transactional
    public void delete(Long id) {
        Student student = getStudent(id);
        student.setActive(false);
        repository.save(student);
        log.info("Eliminar estudiante: id={}, dni={}, firstName={}, lastName={}, promotion={}",
                student.getId(), student.getDni(), student.getFirstName(), student.getLastName(), student.getPromotion());
    }

    @Transactional
    public StudentResponse restore(Long id) {
        Student student = getStudent(id);
        student.setActive(true);
        Student restored = repository.save(student);
        log.info("Restaurar estudiante: id={}, dni={}, firstName={}, lastName={}, promotion={}",
                restored.getId(), restored.getDni(), restored.getFirstName(), restored.getLastName(), restored.getPromotion());
        return StudentResponse.from(restored);
    }

    private Student getStudent(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Estudiante no encontrado"));
    }

    private void copy(StudentRequest request, Student student) {
        student.setDni(request.dni());
        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setPromotion(request.promotion());
        student.setDate(request.date());
    }
}

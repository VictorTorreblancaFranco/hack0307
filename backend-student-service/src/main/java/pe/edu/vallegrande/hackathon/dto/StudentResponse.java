package pe.edu.vallegrande.hackathon.dto;

import java.time.LocalDate;
import pe.edu.vallegrande.hackathon.model.Student;

public record StudentResponse(
        Long id,
        String dni,
        String firstName,
        String lastName,
        String promotion,
        LocalDate date,
        boolean active
) {

    public static StudentResponse from(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getDni(),
                student.getFirstName(),
                student.getLastName(),
                student.getPromotion(),
                student.getDate(),
                student.isActive()
        );
    }
}

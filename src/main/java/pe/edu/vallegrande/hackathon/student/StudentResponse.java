package pe.edu.vallegrande.hackathon.student;

import java.time.LocalDate;

public record StudentResponse(
        Long id,
        String dni,
        String firstName,
        String lastName,
        String promotion,
        LocalDate date,
        boolean active
) {

    static StudentResponse from(Student student) {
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

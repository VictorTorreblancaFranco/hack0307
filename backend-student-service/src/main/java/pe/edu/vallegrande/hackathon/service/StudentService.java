package pe.edu.vallegrande.hackathon.service;

import java.util.List;
import pe.edu.vallegrande.hackathon.dto.StudentRequest;
import pe.edu.vallegrande.hackathon.dto.StudentResponse;

public interface StudentService {

    List<StudentResponse> findAll();

    StudentResponse findById(Long id);

    StudentResponse create(StudentRequest request);

    StudentResponse update(Long id, StudentRequest request);

    void delete(Long id);

    StudentResponse restore(Long id);
}

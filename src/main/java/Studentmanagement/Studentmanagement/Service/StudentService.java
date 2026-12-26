package Studentmanagement.Studentmanagement.Service;

import Studentmanagement.Studentmanagement.Entity.Student;
import Studentmanagement.Studentmanagement.Repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student saveStudent(Student student) {

        String email = student.getStudentEmail();

        if (email == null || email.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Email is required");
        }

        email = email.trim();
        student.setStudentEmail(email);

        if (studentRepository.existsByStudentEmailIgnoreCase(email)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already registered");
        }

        student.setStudentId(null);

        return studentRepository.save(student);
    }
}

package Studentmanagement.Studentmanagement.Repository;

import Studentmanagement.Studentmanagement.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    boolean existsByStudentEmailIgnoreCase(String studentEmail);
}
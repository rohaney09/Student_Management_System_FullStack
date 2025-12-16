package org.example.studentspringboot.respository;

import org.example.studentspringboot.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Integer> {

    Long id(Integer id);
}

package org.example.studentspringboot.service;

import org.example.studentspringboot.dto.requestdto.StudentRequestDTO;
import org.example.studentspringboot.dto.responsedto.StudentResponceDTO;
import org.example.studentspringboot.entity.Student;

import java.util.List;

public interface StudentService {
    void createStudent(StudentRequestDTO studentRequestDTO);


    List<StudentResponceDTO> getStudent();

    StudentResponceDTO getStudentById(Integer id);
}

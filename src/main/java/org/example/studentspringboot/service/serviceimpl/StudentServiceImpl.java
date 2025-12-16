package org.example.studentspringboot.service.serviceimpl;

import lombok.AllArgsConstructor;
import org.example.studentspringboot.dto.requestdto.StudentRequestDTO;
import org.example.studentspringboot.dto.responsedto.StudentResponceDTO;
import org.example.studentspringboot.entity.Student;
import org.example.studentspringboot.exception.DataNotFoundException;
import org.example.studentspringboot.respository.StudentRepository;
import org.example.studentspringboot.service.StudentService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService {


    private final StudentRepository studentRepository;


    @Override
    public void createStudent(StudentRequestDTO studentRequestDTO) {
     Student student = new Student();
//    student.setName(studentRequestDTO.getName());
//    student.setEmail(studentRequestDTO.getEmail());
//    student.setPassword(studentRequestDTO.getPassword());

        BeanUtils.copyProperties(studentRequestDTO,student);

    //store in db the entity object
    studentRepository.save(student);


    }

    @Override
    public List<StudentResponceDTO> getStudent() {
        List<Student> all = studentRepository.findAll();
        List<StudentResponceDTO> studentResponceDTOS = new ArrayList<>();

        for (Student student : all) {
            StudentResponceDTO studentResponceDTO = new StudentResponceDTO();
            studentResponceDTO.setId(student.getId());
            studentResponceDTO.setName(student.getName());
            studentResponceDTO.setEmail(student.getEmail());
            studentResponceDTOS.add(studentResponceDTO);
        }
        return studentResponceDTOS;
    }

    @Override
    public StudentResponceDTO getStudentById(Integer id) {
    studentRepository.findById(id).orElseThrow(()-> new DataNotFoundException("Data Not found Exception"));
        StudentResponceDTO studentResponceDTO = new StudentResponceDTO();

        BeanUtils.copyProperties(studentResponceDTO,studentResponceDTO);

        return  studentResponceDTO;
    }

}

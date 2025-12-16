package org.example.studentspringboot.dto.requestdto;


import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class StudentRequestDTO {
    private String name;
    private String email;
    private String password;
}

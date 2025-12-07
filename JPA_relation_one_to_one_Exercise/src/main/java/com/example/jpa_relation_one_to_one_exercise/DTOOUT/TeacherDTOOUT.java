package com.example.jpa_relation_one_to_one_exercise.DTOOUT;

import com.example.jpa_relation_one_to_one_exercise.Models.Course;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class TeacherDTOOUT {
    private Integer id;
    private String name;
    private Integer age;
    private String email;
    private Integer salary;
    private String area;
    private String street;
    private Integer buildingNumber;
    private List<Course> courses;
}
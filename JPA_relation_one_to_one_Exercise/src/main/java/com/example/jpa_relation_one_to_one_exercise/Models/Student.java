package com.example.jpa_relation_one_to_one_exercise.Models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.util.Set;

@Entity
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "name must be filled")
    private String name;
    @NotNull(message = "age must be filled")
    private Integer age;
    @NotEmpty(message = "major must be filled")
    @Pattern(regexp = "^(IS|IT|CS)$",message = "major must be: 'IS', 'IT' or 'CS'")
    private String major;
    @ManyToMany(mappedBy = "students")
    private Set<Course> courses;
}

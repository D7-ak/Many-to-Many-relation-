package com.example.jpa_relation_one_to_one_exercise.Models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "name can't be empty")
    @Size(min = 3,message = "name must be 3 litters at least")
    private String name;
    @NotNull(message = "age must be filled")
    @Positive(message = "age must be positive number")
    private Integer age;
    @Email(message = "email format must be correct")
    @NotEmpty(message = "email must not be empty")
    private String email;
    @NotNull(message = "salary must be filled")
    @Positive(message = "salary must be positive number")
    private Integer salary;

    @OneToOne(cascade = CascadeType.ALL,mappedBy = "teacher")
    @PrimaryKeyJoinColumn
    private Address address;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "teacher")
    private Set<Course> courses;
}
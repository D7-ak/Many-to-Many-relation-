package com.example.jpa_relation_one_to_one_exercise.Repo;

import com.example.jpa_relation_one_to_one_exercise.Models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentsRepo extends JpaRepository<Student,Integer> {
    Student findStudentById(Integer id);

}

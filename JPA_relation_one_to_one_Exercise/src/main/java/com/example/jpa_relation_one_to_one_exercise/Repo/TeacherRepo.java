package com.example.jpa_relation_one_to_one_exercise.Repo;

import com.example.jpa_relation_one_to_one_exercise.Models.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepo extends JpaRepository<Teacher,Integer> {
    Teacher findTeacherById(Integer id);
}

package com.example.jpa_relation_one_to_one_exercise.Repo;

import com.example.jpa_relation_one_to_one_exercise.Models.Course;
import com.example.jpa_relation_one_to_one_exercise.Models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepo extends JpaRepository<Course,Integer> {
    Course findCoursesById(Integer id);
    List<Course> findCoursesByTeacher_Id(Integer teacherId);
    @Query("select c from Course c join c.students s where s.id = ?1")
    List<Course> getAllCoursesByStudentId(Integer studentId);

}

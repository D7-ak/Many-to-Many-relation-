package com.example.jpa_relation_one_to_one_exercise.Serviceses;

import com.example.jpa_relation_one_to_one_exercise.Api.ApiException;
import com.example.jpa_relation_one_to_one_exercise.DTOOUT.CourseDTOOUT;
import com.example.jpa_relation_one_to_one_exercise.Models.Course;
import com.example.jpa_relation_one_to_one_exercise.Models.Student;
import com.example.jpa_relation_one_to_one_exercise.Models.Teacher;
import com.example.jpa_relation_one_to_one_exercise.Repo.CourseRepo;
import com.example.jpa_relation_one_to_one_exercise.Repo.TeacherRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepo courseRepo;
    private final TeacherRepo teacherRepo;

    public List<Course> getAllCourses(){
        return courseRepo.findAll();
    }

    public void addCourse(Course course){
        courseRepo.save(course);
    }

    public void updateCourse(Integer id, Course course){
        Course oldCourse=courseRepo.findCoursesById(id);
        if (oldCourse==null){
            throw new ApiException("Course ID not found");
        }
        oldCourse.setName(course.getName());
        courseRepo.save(oldCourse);
    }

    public void deleteCourse(Integer id){
        Course course=courseRepo.findCoursesById(id);
        if (course==null){
            throw new ApiException("Course ID not found");
        }
        courseRepo.delete(course);
    }

    public void assignTeacherToCourse(Integer teacherId,Integer courseId){
        Teacher teacher=teacherRepo.findTeacherById(teacherId);
        Course course=courseRepo.findCoursesById(courseId);
        if (teacher==null){
            throw new ApiException("teacher ID not found");
        }
        if (course==null){
            throw new ApiException("Course ID not found");
        }
        course.setTeacher(teacher);
        courseRepo.save(course);
    }

    public CourseDTOOUT getCourseInfo(Integer courseId){
        Course course=courseRepo.findCoursesById(courseId);
        if (course==null){
            throw new ApiException("Course ID not found");
        }
        Teacher teacher=teacherRepo.findTeacherById(course.getTeacher().getId());
        if (teacher==null){
            throw new ApiException("teacher name not set yet");
        }
        return new CourseDTOOUT(teacher.getName());
    }
    
    public Set<Student> getAllStudents(Integer course_id){
        Course course=courseRepo.findCoursesById(course_id);
        if (course==null){
            throw new ApiException("Course ID not found");
        }
        return course.getStudents();
    }

}

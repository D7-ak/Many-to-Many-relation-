package com.example.jpa_relation_one_to_one_exercise.Serviceses;

import com.example.jpa_relation_one_to_one_exercise.Api.ApiException;
import com.example.jpa_relation_one_to_one_exercise.DTO.StudentUpdateMajorDTO;
import com.example.jpa_relation_one_to_one_exercise.Models.Course;
import com.example.jpa_relation_one_to_one_exercise.Models.Student;
import com.example.jpa_relation_one_to_one_exercise.Repo.CourseRepo;
import com.example.jpa_relation_one_to_one_exercise.Repo.StudentsRepo;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentsRepo studentsRepo;
    private final CourseRepo courseRepo;

    public List<Student> getAllStudents(){
        return studentsRepo.findAll();
    }

    public void addStudent(Student student){
        studentsRepo.save(student);
    }

    public void updateStudent(Integer student_id ,Student student){
        Student oldStudent= studentsRepo.findStudentById(student_id);
        if(oldStudent==null){
            throw new ApiException("student ID not found");
        }
        oldStudent.setAge(student.getAge());
        oldStudent.setMajor(student.getMajor());
        oldStudent.setName(student.getName());
        studentsRepo.save(oldStudent);
    }

    public void deleteStudent(Integer student_id){
        Student oldStudent= studentsRepo.findStudentById(student_id);
        if(oldStudent==null){
            throw new ApiException("student ID not found");
        }
        studentsRepo.delete(oldStudent);
    }


    public void assignStudentAndCourse(Integer student_id,Integer course_id){
        Student student=studentsRepo.findStudentById(student_id);
        Course course=courseRepo.findCoursesById(course_id);
        if(course==null||student==null){
            throw new ApiException("course or student ID not found");
        }
        student.getCourses().add(course);
        course.getStudents().add(student);
        studentsRepo.save(student);
        courseRepo.save(course);
    }


    public void updateMajor(StudentUpdateMajorDTO studentUpdateMajorDTO){
        Student student=studentsRepo.findStudentById(studentUpdateMajorDTO.getStudent_id());
        if (student==null){
            throw new ApiException("student id not found");
        }
        if (student.getMajor().equalsIgnoreCase(studentUpdateMajorDTO.getMajor())){
            throw new ApiException("");
        }
        List<Course> courses=courseRepo.getAllCoursesByStudentId(studentUpdateMajorDTO.getStudent_id());
        for (Course c:courses){
            c.getStudents().remove(student);
            courseRepo.save(c);
        }
        student.setMajor(studentUpdateMajorDTO.getMajor());
        student.getCourses().clear();
        studentsRepo.save(student);
    }



}

package com.example.jpa_relation_one_to_one_exercise.Controllers;

import com.example.jpa_relation_one_to_one_exercise.Api.ApiResponse;
import com.example.jpa_relation_one_to_one_exercise.DTO.StudentUpdateMajorDTO;
import com.example.jpa_relation_one_to_one_exercise.Models.Student;
import com.example.jpa_relation_one_to_one_exercise.Serviceses.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllStudents(){
        return ResponseEntity.status(200).body(studentService.getAllStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student){
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("student added successfully"));
    }

    @PutMapping("/update/{student_id}")
    public ResponseEntity<?> updateStudent(@PathVariable Integer student_id,@RequestBody @Valid Student student){
        studentService.updateStudent(student_id,student);
        return ResponseEntity.status(200).body(new ApiResponse("student updated successfully"));
    }

    @DeleteMapping("/delete{student_id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Integer student_id){
        studentService.deleteStudent(student_id);
        return ResponseEntity.status(200).body(new ApiResponse("student deleted successfully"));
    }

    @PutMapping("assign/{student_id}/{course_id}")
    public ResponseEntity<?> assignStudentAndCourse(@PathVariable Integer student_id,@PathVariable Integer course_id){
        studentService.assignStudentAndCourse(student_id,course_id);
        return ResponseEntity.status(200).body(new ApiResponse("student added course successfully"));
    }

    @PutMapping("update-major")
    public ResponseEntity<?> updateMajor(@RequestBody @Valid StudentUpdateMajorDTO studentUpdateMajorDTO){
        studentService.updateMajor(studentUpdateMajorDTO);
        return ResponseEntity.status(200).body(new ApiResponse("student major updated successfully"));
    }



    }

package com.example.jpa_relation_one_to_one_exercise.Controllers;

import com.example.jpa_relation_one_to_one_exercise.Api.ApiResponse;
import com.example.jpa_relation_one_to_one_exercise.Models.Course;
import com.example.jpa_relation_one_to_one_exercise.Serviceses.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/course")
public class CourseController {
    private final CourseService courseService;

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody @Valid Course course){
        courseService.addCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("Course added successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getCourses(){
        return ResponseEntity.status(200).body(courseService.getAllCourses());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer id, @RequestBody @Valid Course course){
        courseService.updateCourse(id,course);
        return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer id){
        courseService.deleteCourse(id);
        return ResponseEntity.status(200).body(new ApiResponse("Course delete successfully"));
    }

    @PutMapping("/assign-teacher-to-course/{teacherId}/{courseId}")
    public ResponseEntity<?> assignTeacherToCourse(@PathVariable Integer teacherId, @PathVariable Integer courseId){
        courseService.assignTeacherToCourse(teacherId,courseId);
        return ResponseEntity.status(200).body(new ApiResponse("successfully assigned"));
    }

    @GetMapping("/get-course-info/{courseId}")
    public ResponseEntity<?> getCourseInfo(@PathVariable Integer courseId){
        return ResponseEntity.status(200).body(courseService.getCourseInfo(courseId));
    }

    @GetMapping("/get-all-students/{course_id}")
    public ResponseEntity<?> getAllStudents(@PathVariable Integer course_id){
        return ResponseEntity.status(200).body(courseService.getAllStudents(course_id));
    }

}

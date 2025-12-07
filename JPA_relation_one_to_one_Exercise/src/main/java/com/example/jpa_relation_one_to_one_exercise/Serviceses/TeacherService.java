package com.example.jpa_relation_one_to_one_exercise.Serviceses;


import com.example.jpa_relation_one_to_one_exercise.Api.ApiException;
import com.example.jpa_relation_one_to_one_exercise.DTOOUT.TeacherDTOOUT;
import com.example.jpa_relation_one_to_one_exercise.Models.Address;
import com.example.jpa_relation_one_to_one_exercise.Models.Course;
import com.example.jpa_relation_one_to_one_exercise.Models.Teacher;
import com.example.jpa_relation_one_to_one_exercise.Repo.AddressRepo;
import com.example.jpa_relation_one_to_one_exercise.Repo.CourseRepo;
import com.example.jpa_relation_one_to_one_exercise.Repo.TeacherRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Currency;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {
    private final TeacherRepo teacherRepo;
    private final AddressRepo addressRepo;
    private final CourseRepo courseRepo;

    public List<Teacher> getAllTeacher(){
        return teacherRepo.findAll();
    }

    public void addTeacher(Teacher teacher){
        teacherRepo.save(teacher);
    }

    public void updateTeacher(Integer id,Teacher teacher){
        Teacher oldTeacher = teacherRepo.findTeacherById(id);
        if(oldTeacher==null){
            throw new ApiException("teacher id not found");
        }
        oldTeacher.setAddress(teacher.getAddress());
        oldTeacher.setName(teacher.getName());
        oldTeacher.setSalary(teacher.getSalary());
        oldTeacher.setEmail(teacher.getEmail());
        teacherRepo.save(oldTeacher);
    }

    public void deleteTeacher(Integer id){
        Teacher teacher=teacherRepo.findTeacherById(id);
        if(teacher==null){
            throw new ApiException("teacher id not found");
        }
        teacherRepo.delete(teacher);
    }

    public Teacher getTeacherById(Integer id){
        Teacher teacher=teacherRepo.findTeacherById(id);
        if(teacher==null){
            throw new ApiException("teacher ID not found");
        }
        return teacher;
    }

    public TeacherDTOOUT getInfoByID(Integer id){
        Teacher teacher=teacherRepo.findTeacherById(id);
        if(teacher==null){
            throw new ApiException("teacher id not found");
        }
        Address address=addressRepo.findAddressesById(teacher.getAddress().getId());
        List<Course> courses=courseRepo.findCoursesByTeacher_Id(teacher.getId());
        return new TeacherDTOOUT(teacher.getId(), teacher.getName(), teacher.getAge(), teacher.getEmail(), teacher.getSalary(), address.getArea(), address.getStreet(), address.getBuildingNumber(), courses);
    }

}

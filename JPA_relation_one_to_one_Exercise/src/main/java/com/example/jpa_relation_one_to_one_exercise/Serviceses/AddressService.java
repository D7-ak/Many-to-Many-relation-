package com.example.jpa_relation_one_to_one_exercise.Serviceses;


import com.example.jpa_relation_one_to_one_exercise.Api.ApiException;
import com.example.jpa_relation_one_to_one_exercise.DTO.AddressDTO;
import com.example.jpa_relation_one_to_one_exercise.Models.Address;
import com.example.jpa_relation_one_to_one_exercise.Models.Teacher;
import com.example.jpa_relation_one_to_one_exercise.Repo.AddressRepo;
import com.example.jpa_relation_one_to_one_exercise.Repo.TeacherRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {
    private final TeacherRepo teacherRepo;
    private final AddressRepo addressRepo;

    public void addAddress(AddressDTO addressDTO){
        Teacher teacher=teacherRepo.findTeacherById(addressDTO.getTeacher_id());
        if(teacher==null){
            throw new ApiException("teacher id not found");
        }
        Address address=new Address(null,addressDTO.getArea(),addressDTO.getStreet(),addressDTO.getBuildingNumber(),teacher);
        addressRepo.save(address);
    }

    public void updateAddress(AddressDTO addressDTO){
        Address address=addressRepo.findAddressesById(addressDTO.getTeacher_id());
        if(address==null){
            throw new ApiException("address id not found");
        }
        address.setArea(addressDTO.getArea());
        address.setStreet(addressDTO.getStreet());
        address.setBuildingNumber(addressDTO.getBuildingNumber());
        addressRepo.save(address);
    }

    public void deleteAddress(Integer id){
        Address address=addressRepo.findAddressesById(id);
        if(address==null){
            throw new ApiException("address id not found");
        }
        addressRepo.delete(address);
    }
}
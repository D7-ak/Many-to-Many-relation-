package com.example.jpa_relation_one_to_one_exercise.DTO;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class AddressDTO {

    @NotNull(message = "teacher id must not be null")
    private Integer teacher_id;
    @NotEmpty(message = "area can't be empty")
    @Size(min = 5,message = "area must be 5 litters at least")
    private String area;
    @NotEmpty(message = "street can't be empty")
    @Size(min = 5,message = "street must be 5 litters at least")
    private String street;
    @NotNull(message = "building Number must be filled")
    @Positive(message = "building Number must be positive number")
    private Integer buildingNumber;
}

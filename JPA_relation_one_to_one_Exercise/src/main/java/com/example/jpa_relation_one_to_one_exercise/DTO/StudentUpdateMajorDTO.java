package com.example.jpa_relation_one_to_one_exercise.DTO;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class StudentUpdateMajorDTO {
    @NotNull(message = "student id must be filled")
    private Integer student_id;
    @NotEmpty(message = "major must be filled")
    @Pattern(regexp = "^(IS|IT|CS)$",message = "major must be: 'IS', 'IT' or 'CS'")
    private String major;
}

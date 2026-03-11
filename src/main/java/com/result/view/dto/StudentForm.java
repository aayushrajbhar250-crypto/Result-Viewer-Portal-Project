package com.result.view.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.result.view.entity.Mark;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentForm {


    @NotBlank(message = "Name is required....")
    private String name;

    @Email(message = "Invalid Email...")
    @NotBlank(message = "Email is required!!")
    private String email;

    @NotBlank(message = "RollNumber Is Required....")
    private String rollNumber;

    @NotBlank(message = "Address is required....")
    private String address;

    @NotBlank(message = "SchoolName is required....")
    private String schoolName;

    private String photoName;

//    @NotBlank(message = "Dob is required....")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "DOB is required!!")
    private LocalDate dateOfBirth;

    @NotBlank(message = "Standard is required....")
    private String standard;

    @NotBlank(message = "fatherName is required....")
    private String fatherName;

    @NotBlank(message = "gender is required....")
    private String gender;

    private List<MarksForm> marks = new ArrayList<> ();

}

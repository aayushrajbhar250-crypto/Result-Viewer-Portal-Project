package com.result.view.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RequestResultForm {

    @NotBlank(message = "Enter roll number !!")
    private String rollNumber;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "Dob is required....")
    private LocalDate dateOfBirth;
}

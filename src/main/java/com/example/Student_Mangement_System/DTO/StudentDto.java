package com.example.Student_Mangement_System.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
// dto
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDto {
    private long id;
    private String FirstName;
    private String LastName;
    private String Email;
}

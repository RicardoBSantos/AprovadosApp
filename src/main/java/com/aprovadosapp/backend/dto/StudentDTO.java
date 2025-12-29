package com.aprovadosapp.backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StudentDTO {
    
    @NotBlank(message = "Name is required")
    private String name;
    
    private String email;
    private String course;
}

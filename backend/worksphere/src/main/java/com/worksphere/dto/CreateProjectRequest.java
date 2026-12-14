package com.worksphere.dto;

import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;

public class CreateProjectRequest {

    
    @NotBlank(message = "Name cannot be blank")
    @Size(min = 3,
            max = 100,
            message = "Project name must be between 3 and 100 characters")
    private String name;

    @Size(
        max = 500,
        message = "Description cannot exceed 500 characters"
    )
    private String description;

    public CreateProjectRequest(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

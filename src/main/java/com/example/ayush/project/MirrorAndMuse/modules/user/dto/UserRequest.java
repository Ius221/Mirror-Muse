package com.example.ayush.project.MirrorAndMuse.modules.user.dto;

import com.example.ayush.project.MirrorAndMuse.modules.user.enums.Gender;
import jakarta.validation.constraints.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserRequest {

    @NotNull(message = "Name cannot be null")
    @Size(min = 2, max = 30, message = "Name must be between 2 and 30 characters")
    private String name;

    @NotNull(message = "Age cannot be null")
    @Min(value = 10, message = "Age must be at least 10")
    @Max(value = 90, message = "Age cannot exceed 90")
    private Integer age;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Please provide a valid email address")
    private String email;

    @NotNull(message = "Gender cannot be null")
    private Gender gender;

    @NotNull(message = "Phone number cannot be null")
    @Positive(message = "Phone number must be positive")
    private Long phoneNumber;
}
package com.example.ayush.project.MirrorAndMuse.modules.user.dto;

import com.example.ayush.project.MirrorAndMuse.common.validation.OnCreate;
import com.example.ayush.project.MirrorAndMuse.common.validation.OnUpdate;
import com.example.ayush.project.MirrorAndMuse.modules.user.enums.Gender;
import jakarta.validation.constraints.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserRequest {

    @NotNull(message = "Name cannot be null", groups = OnCreate.class)
    @Size(min = 2, max = 30,
            message = "Name must be between 2 and 30 characters",
            groups = {OnCreate.class, OnUpdate.class}
    )
    private String name;

    @NotNull(message = "Age cannot be null", groups = OnCreate.class)
    @Min(value = 10,
            message = "Age must be at least 10",
            groups = {OnCreate.class, OnUpdate.class}
    )
    @Max(value = 90,
            message = "Age cannot exceed 90",
            groups = {OnCreate.class, OnUpdate.class}
    )
    private Integer age;

    @NotBlank(message = "Email cannot be empty", groups = OnCreate.class)
    @Email(
            message = "Please provide a valid email address",
            groups = {OnCreate.class, OnUpdate.class}
    )
    private String email;

    @NotNull(message = "Gender cannot be null", groups = OnCreate.class)
    private Gender gender;

    @NotNull(message = "Phone number cannot be null", groups = OnCreate.class)
    @Positive(
            message = "Phone number must be positive",
            groups = {OnCreate.class, OnUpdate.class}
    )
    private Long phoneNumber;
}
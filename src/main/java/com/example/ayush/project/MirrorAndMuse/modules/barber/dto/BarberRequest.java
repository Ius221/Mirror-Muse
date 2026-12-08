package com.example.ayush.project.MirrorAndMuse.modules.barber.dto;

import com.example.ayush.project.MirrorAndMuse.common.validation.OnCreate;
import com.example.ayush.project.MirrorAndMuse.common.validation.OnUpdate;
import com.example.ayush.project.MirrorAndMuse.modules.barber.enums.Speciality;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserRequest;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BarberRequest extends UserRequest {

    @NotNull(message = "Specialist list cannot be null", groups = OnCreate.class)
    @NotEmpty(message = "Specialist list cannot be empty", groups = OnCreate.class)
    private Set<Speciality> specialist;

    @NotNull(
            message = "Experience year is required",
            groups = OnCreate.class
    )
    @Min(value = 1,
            message = "Experience must be at least 1 year",
            groups = {OnCreate.class, OnUpdate.class}
    )
    @Max(value = 30,
            message = "Experience cannot exceed 30 years",
            groups = {OnCreate.class, OnUpdate.class}
    )
    private Integer experienceYear;
}
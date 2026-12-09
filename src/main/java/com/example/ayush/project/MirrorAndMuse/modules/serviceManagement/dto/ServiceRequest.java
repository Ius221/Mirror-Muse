package com.example.ayush.project.MirrorAndMuse.modules.serviceManagement.dto;

import com.example.ayush.project.MirrorAndMuse.common.validation.OnCreate;
import com.example.ayush.project.MirrorAndMuse.common.validation.OnUpdate;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ServiceRequest {
    @NotBlank(message = "Service name is required", groups = OnCreate.class)
    @Size(min = 2, max = 100,
            message = "Service name must be between 2 and 100 characters",
            groups = {
                    OnCreate.class,
                    OnUpdate.class
            })
    private String name;

    @Size(max = 500,
            message = "Description cannot exceed 500 characters",
            groups = {
                    OnCreate.class,
                    OnUpdate.class
            })
    private String description;

    @NotNull(message = "Service price is required", groups = OnCreate.class)
    @DecimalMin(value = "100",
            message = "Service price must be greater than 100",
            groups = {
                    OnCreate.class,
                    OnUpdate.class
            })
    @Digits(integer = 4, fraction = 2,
            message = "Service price must have at most 4 integer digits and 2 decimal places",
            groups = {
                    OnCreate.class,
                    OnUpdate.class
            })
    @Max(value = 4999,
            message = "Service price cannot exceed 4999",
            groups = {
                    OnCreate.class,
                    OnUpdate.class
            })
    private BigDecimal price;

    @NotNull(message = "Service duration is required", groups = OnCreate.class)
    @Min(value = 20,
            message = "Service duration must be at least 20 minute",
            groups = {
                    OnCreate.class,
                    OnUpdate.class
            })
    @Max(value = 90,
            message = "Service duration cannot exceed 90 minutes",
            groups = {
                    OnCreate.class,
                    OnUpdate.class
            })
    private Integer duration;

    @NotNull(message = "Service active status is required", groups = OnCreate.class)
    private Boolean isActive;

}

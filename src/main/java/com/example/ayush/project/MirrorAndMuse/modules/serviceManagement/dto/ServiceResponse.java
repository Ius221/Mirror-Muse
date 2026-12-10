package com.example.ayush.project.MirrorAndMuse.modules.serviceManagement.dto;

import com.example.ayush.project.MirrorAndMuse.modules.user.enums.Gender;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@JsonPropertyOrder({
        "id",
        "name",
        "price",
        "duration",
        "description",
        "isActive",
})
public class ServiceResponse {
    private String id;
    private String name;
    private Double price;
    private Integer duration;
    private String description;
    private Boolean isActive;
}

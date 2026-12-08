package com.example.ayush.project.MirrorAndMuse.modules.barber.dto;

import com.example.ayush.project.MirrorAndMuse.modules.barber.enums.Speciality;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@JsonPropertyOrder({
        "experienceYear",
        "specialist"
})
public class BarberResponse {
    private Set<Speciality> specialist;
    private Integer experienceYear;
}

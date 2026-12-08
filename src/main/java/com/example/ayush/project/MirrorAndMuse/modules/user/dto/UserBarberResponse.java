package com.example.ayush.project.MirrorAndMuse.modules.user.dto;

import com.example.ayush.project.MirrorAndMuse.modules.barber.dto.BarberResponse;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@JsonPropertyOrder({
        "id",
        "name",
        "age",
        "email",
        "gender",
        "phoneNumber",
        "barberResponse"
})
public class UserBarberResponse extends UserResponse {
    private BarberResponse barberResponse;
}

package com.example.ayush.project.MirrorAndMuse.modules.user.dto;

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
        "age",
        "email",
        "gender",
        "phoneNumber",
})
public class UserResponse {
    private String id;
    private String name;
    private Integer age;
    private String email;
    private Gender gender;
    private Long phoneNumber;
}

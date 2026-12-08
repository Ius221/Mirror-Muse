package com.example.ayush.project.MirrorAndMuse.modules.user.dto;

import com.example.ayush.project.MirrorAndMuse.modules.user.enums.Gender;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserResponse {
    private String id;
    private String name;
    private Integer age;
    private String email;
    private Gender gender;
    private Long phoneNumber;
}

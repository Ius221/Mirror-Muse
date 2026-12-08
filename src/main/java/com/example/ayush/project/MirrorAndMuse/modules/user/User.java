package com.example.ayush.project.MirrorAndMuse.modules.user;

import com.example.ayush.project.MirrorAndMuse.common.entity.BaseEntity;
import com.example.ayush.project.MirrorAndMuse.modules.barber.Barber;
import com.example.ayush.project.MirrorAndMuse.modules.user.enums.Gender;
import com.example.ayush.project.MirrorAndMuse.modules.user.enums.Roles;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import lombok.*;

@Entity
@Table(name = "users", uniqueConstraints = {
        @UniqueConstraint(columnNames = "email")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Transactional
@Builder
public class User extends BaseEntity {
    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false)
    private String email;

    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Column(nullable = false)
    private Long phoneNumber;

    @Column(nullable = false)
    private Boolean isActive = true;

    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private Roles roles;

    // =======================
    // Relationship Declared
    // =======================
    @OneToOne(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER
    )
    @JsonIgnore
    private Barber barber;

}

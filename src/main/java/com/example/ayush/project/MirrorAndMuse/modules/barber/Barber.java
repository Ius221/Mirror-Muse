package com.example.ayush.project.MirrorAndMuse.modules.barber;

import com.example.ayush.project.MirrorAndMuse.common.entity.BaseEntity;
import com.example.ayush.project.MirrorAndMuse.modules.user.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import lombok.*;
import com.example.ayush.project.MirrorAndMuse.modules.barber.enums.Speciality;

import java.util.Set;

@Entity
@Table(name = "barbers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Transactional
@Builder
public class Barber extends BaseEntity {

    @ElementCollection
    @CollectionTable(
            name = "barber_specialists",
            joinColumns = @JoinColumn(name = "barber_id")
    )
    @Enumerated(EnumType.STRING)
    private Set<Speciality> specialist;

    private Integer experienceYear;

    // =======================
    // Relationship Declared
    // =======================
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    @Override
    public String toString() {
        return "Barber{" +
                "specialist=" + specialist +
                ", experienceYear=" + experienceYear +
                '}';
    }
}

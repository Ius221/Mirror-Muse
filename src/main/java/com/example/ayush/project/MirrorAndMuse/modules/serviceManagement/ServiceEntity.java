package com.example.ayush.project.MirrorAndMuse.modules.serviceManagement;

import com.example.ayush.project.MirrorAndMuse.common.entity.SoftDeletableEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.transaction.Transactional;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "services")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Transactional
@Builder
@SQLDelete(sql = "update services set deleted_at = CURRENT_TIMESTAMP where id = ?")
@SQLRestriction("deleted_at is null")
public class ServiceEntity extends SoftDeletableEntity {
    private String name;
    private Double price;
    private Integer duration;
    private String description;
    private Boolean isActive;
}

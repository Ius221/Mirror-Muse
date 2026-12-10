package com.example.ayush.project.MirrorAndMuse.modules.serviceManagement;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ServiceRepository extends JpaRepository<ServiceEntity, String> {
    Optional<ServiceEntity> findByName(String name);

    @Query("""
            SELECT s FROM ServiceEntity s
            where lower(s.name) like lower(concat('%',:search,'%'))
            or lower(s.description) like lower(concat('%',:search,'%'))
            """)
    Page<ServiceEntity> searchNameAndDescription(@Param("search") String search, Pageable pageable);

}

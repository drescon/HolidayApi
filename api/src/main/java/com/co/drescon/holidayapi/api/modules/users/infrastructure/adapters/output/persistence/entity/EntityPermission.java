package com.co.drescon.holidayapi.api.modules.users.infrastructure.adapters.output.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "permissions")
@EntityListeners(AuditingEntityListener.class)
public class EntityPermission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @ColumnDefault("'Sin descripción'")
    @Column(name = "description")
    private String description;

    @ColumnDefault("1")
    @Column(name = "enabled")
    private Boolean enabled;

    @ColumnDefault("current_timestamp()")
    @Column(name = "creation_date")
    @CreatedDate
    private LocalDateTime creationDate;

    @LastModifiedDate
    @Column(name = "modification_date")
    private LocalDateTime modificationDate;

}
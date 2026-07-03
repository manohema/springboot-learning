package com.example.demo.entity;

import java.io.Serializable;
import java.util.Date;



import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.MappedSuperclass;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@MappedSuperclass
@Getter
@Setter
@EqualsAndHashCode
@ToString
@jakarta.persistence.EntityListeners(AuditingEntityListener.class)
public class BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;
    @jakarta.persistence.Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true)
    protected Integer id;

    @Column(name = "active", nullable = false, columnDefinition = "INT NOT NULL DEFAULT 1")
    protected int active = 1;

    @Column(name = "created_at", insertable = true, updatable = false)
    @CreatedDate
    protected Date createdAt;

    @Column(name = "updated_at", insertable = true, updatable = true)
    @LastModifiedDate
    protected Date updatedAt;

    @Column(name = "created_by", insertable = true, updatable = false)
    @CreatedBy
    protected Integer createdBy;

    @Column(name = "updated_by", insertable = true, updatable = true)
    @LastModifiedBy
    protected Integer updatedBy;

}
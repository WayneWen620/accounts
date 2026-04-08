package com.eazybytes.accounts.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
@Getter
@Setter
@ToString
@MappedSuperclass
public class BaseEntity {
    @Column(name = "CREATE_AT",updatable = false)
    private LocalDateTime createdAt;
    @Column(name = "CREATE_BY",updatable = false)
    private String createBy;
    @Column(name = "UPDATE_AT",insertable = false)
    private LocalDateTime updateAt;
    @Column(name = "UPDATE_BY",insertable = false)
    private String updateBy;
}

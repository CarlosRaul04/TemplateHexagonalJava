/*
 * DEVELOPED BY NEOS AI SOLUTIONS
 * Author: carlo
 * Date: 26/09/2025 10:19
 * Project: Backend
 */

package com.neos.pms.infrastructure.persistence.entity;

import com.neos.pms.domain.model.PlanType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PlanType plan;

    private String phone;
    private String address;
    private String companyId;
    private Integer employeeCount;
}
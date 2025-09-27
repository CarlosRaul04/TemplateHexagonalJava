package com.neos.pms.domain.model;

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

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
  private long id;
  private String name;
  private String email;
  private PlanType plan;
  private String phone;
  private String address;
  private String companyId;
  private Integer employeeCount;
}


//@Entity
//@Table(name = "users")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class User {
//  @Id
//  @GeneratedValue(strategy = GenerationType.IDENTITY)
//  private Long id;
//
//  @Column(nullable = false)
//  private String name;
//
//  @Column(nullable = false, unique = true)
//  private String email;
//
//  // Mapeo del enum PlanType a una columna de String en la base de datos.
//  @Enumerated(EnumType.STRING)
//  @Column(nullable = false)
//  private PlanType plan;
//
//  // Campos adicionales para planes superiores (pueden ser nulos para planes
//  // inferiores)
//  private String phone;
//  private String address;
//  private String companyId;
//  private Integer employeeCount;
//}

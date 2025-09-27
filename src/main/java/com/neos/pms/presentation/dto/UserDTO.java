package com.neos.pms.presentation.dto;

import com.neos.pms.domain.model.PlanType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO (Data Transfer Object) para representar un usuario en las respuestas de la API.
// Esto ayuda a controlar qué datos se exponen y puede ser adaptado según el plan.
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
  private Long id;
  private String name;
  private String email;
  private PlanType plan;
  private String phone;
  private String address;
  private String companyId;
  private Integer employeeCount;
  private String[] accessibleFields; // Campos calculados basados en el plan
  private String[] availableFeatures; // Funcionalidades calculadas basadas en el plan

  // Constructor que mapea una entidad User a un UserDTO,
  // aplicando la lógica de campos y funcionalidades por plan.
//  public UserDTO(User user) {
//    this.id = user.getId();
//    this.name = user.getName();
//    this.email = user.getEmail();
//    this.plan = user.getPlan();
//    // Incluir campos solo si el plan lo permite
//    if (user.getPlan().getAccessibleFields().length > 3) { // Si tiene más de los 3 básicos (id, name, email)
//      this.phone = user.getPhone();
//      this.address = user.getAddress();
//    }
//    if (user.getPlan().getAccessibleFields().length > 5) { // Si tiene más de los 5 de Premium
//      this.companyId = user.getCompanyId();
//      this.employeeCount = user.getEmployeeCount();
//    }
//    this.accessibleFields = user.getPlan().getAccessibleFields();
//    this.availableFeatures = user.getPlan().getAvailableFeatures();
//  }
}

package com.neos.service.application;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO para la petición de actualización de los datos de perfil del usuario.
// Contiene todos los campos que un usuario podría querer modificar,
// excluyendo el ID (que va en la URL) y el plan (que tiene su propio endpoint de cambio).
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateUserRequest {
    private String name;
    private String email;
    private String phone;
    private String address;
    private String companyId;
    private Integer employeeCount;
}

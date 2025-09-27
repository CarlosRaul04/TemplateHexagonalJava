/*
 * DEVELOPED BY NEOS AI SOLUTIONS
 * Author: carlo
 * Date: 26/09/2025 09:04
 * Project: Backend
 */

package com.neos.pms.presentation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDTO {
    private String name;
    private String email;
    private String phone;
    private String address;
    private String companyId;
    private Integer employeeCount;
    private String plan; // String('BASIC', 'PREMIUM', etc.)
}

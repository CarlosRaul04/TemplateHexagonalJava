/*
 * DEVELOPED BY NEOS AI SOLUTIONS
 * Author: carlo
 * Date: 26/09/2025 08:18
 * Project: Backend
 */

package com.neos.pms.presentation.mapper;

import com.neos.pms.domain.model.PlanType;
import com.neos.pms.domain.model.User;
import com.neos.pms.presentation.dto.UpdateUserDTO;
import com.neos.pms.presentation.dto.UserDTO;
import com.neos.pms.presentation.dto.UserRequestDTO;
import org.mapstruct.*;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // ---------- Mappings automáticos ----------
    UserDTO toDto(User user);

    User toEntityFromUpdateDto(UpdateUserDTO updateUserDTO);

    @Mapping(target = "id", ignore = true) // id lo maneja la DB
    @Mapping(target = "plan", expression = "java(parsePlanOrThrow(req.getPlan()))")
    User toEntity(UserRequestDTO req);


    // ---------- Post-processing ----------
    @AfterMapping
    default void enrichUserDTO(User user, @MappingTarget UserDTO dto) {
        if (user == null || user.getPlan() == null) {
            dto.setPhone(null);
            dto.setAddress(null);
            dto.setCompanyId(null);
            dto.setEmployeeCount(null);
            dto.setAccessibleFields(new String[0]);
            dto.setAvailableFeatures(new String[0]);
            return;
        }

        int accessible = safeLength(user.getPlan().getAccessibleFields());

        if (accessible > 3) {
            dto.setPhone(user.getPhone());
            dto.setAddress(user.getAddress());
        } else {
            dto.setPhone(null);
            dto.setAddress(null);
        }

        if (accessible > 5) {
            dto.setCompanyId(user.getCompanyId());
            dto.setEmployeeCount(user.getEmployeeCount());
        } else {
            dto.setCompanyId(null);
            dto.setEmployeeCount(null);
        }

        dto.setAccessibleFields(user.getPlan().getAccessibleFields());
        dto.setAvailableFeatures(user.getPlan().getAvailableFeatures());
    }

    // ---------- Helpers ----------
    default int safeLength(String[] arr) {
        return (arr == null) ? 0 : arr.length;
    }

    default PlanType parsePlanOrThrow(String planStr) {
        if (planStr == null || planStr.trim().isEmpty()) {
            return PlanType.BASIC;
        }
        try {
            return PlanType.valueOf(planStr.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Plan inválido: " + planStr, ex);
        }
    }
}

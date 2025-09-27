/*
 * DEVELOPED BY NEOS AI SOLUTIONS
 * Author: carlo
 * Date: 26/09/2025 10:19
 * Project: Backend
 */

package com.neos.pms.infrastructure.persistence.mapper;

import com.neos.pms.domain.model.User;
import com.neos.pms.infrastructure.persistence.entity.UserEntity;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface UserEntityMapper {

    UserEntity toEntity(User user);

    User toDomain(UserEntity userEntity);

}
/*
 * DEVELOPED BY NEOS AI SOLUTIONS
 * Author: carlo
 * Date: 26/09/2025 12:43
 * Project: service
 */

package com.neos.pms.application.port.in;

import com.neos.pms.domain.model.PlanType;
import com.neos.pms.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserUseCase {
    List<User> getAllUsers();

    User addUser(User user);

    Optional<User> changeUserPlan(Long userId, PlanType newPlan);

    Optional<User> updateUserProfile(Long userId, User updatedUserData);

    Optional<User> getUserDetails(Long userId);
}
package com.neos.pms.application.service;

import java.util.List;
import java.util.Optional;

import com.neos.pms.application.port.in.UserUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import com.neos.pms.domain.model.PlanType;
import com.neos.pms.domain.model.User;
import com.neos.pms.application.port.out.UserPort;

// La capa de aplicación/servicio que orquesta los casos de uso y aplica las reglas de negocio.
@Service
public class UserService implements UserUseCase {

    private final UserPort userPort;

    // Inyección de dependencias del repositorio.
    public UserService(UserPort userPort) {
        this.userPort = userPort;
    }

    // Obtiene todos los usuarios y los mapea a DTOs.
    @Override
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userPort.findAll();
    }

    // Añade un nuevo usuario a la base de datos.
    @Override
    @Transactional
    public User addUser(User user) {
        return userPort.save(user);
    }

    // Cambia el plan de un usuario existente.
    // Los datos de campos de planes superiores se retienen en la base de datos
    // incluso si el usuario baja a un plan inferior. La visibilidad es controlada
    @Override
    @Transactional
    public Optional<User> changeUserPlan(Long userId, PlanType newPlan) {
        return userPort.findById(userId)
                .map(user -> {
                    user.setPlan(newPlan);
                    return userPort.save(user);
                });
    }

    // NUEVO MÉTODO: Actualiza los datos de perfil de un usuario.
    @Override
    @Transactional
    public Optional<User> updateUserProfile(Long userId, User updateUserData) {
        return userPort.findById(userId)
                .map(user -> {
                    // Actualiza solo los campos que no son nulos en la petición.
                    // Esto permite actualizaciones parciales (PATCH-like behavior with PUT).
                    if (updateUserData.getName() != null) {
                        user.setName(updateUserData.getName());
                    }
                    if (updateUserData.getEmail() != null) {
                        user.setEmail(updateUserData.getEmail());
                    }
                    if (updateUserData.getPhone() != null) {
                        user.setPhone(updateUserData.getPhone());
                    }
                    if (updateUserData.getAddress() != null) {
                        user.setAddress(updateUserData.getAddress());
                    }
                    if (updateUserData.getCompanyId() != null) {
                        user.setCompanyId(updateUserData.getCompanyId());
                    }
                    if (updateUserData.getEmployeeCount() != null) {
                        user.setEmployeeCount(updateUserData.getEmployeeCount());
                    }

                    // Guarda el usuario actualizado en la base de datos
                    return userPort.save(user);
                });
    }

    // Obtiene los detalles de un usuario, incluyendo campos accesibles y
    // funcionalidades.
    @Override
    @Transactional(readOnly = true)
    public Optional<User> getUserDetails(Long userId) {
        return userPort.findById(userId);
    }
}

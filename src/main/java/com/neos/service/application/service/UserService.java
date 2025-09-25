package com.neos.service.application.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.neos.service.application.UpdateUserRequest;
import com.neos.service.application.UserDTO;
import com.neos.service.domain.PlanType;
import com.neos.service.domain.User;
import com.neos.service.domain.port.UserPort;

// La capa de aplicación/servicio que orquesta los casos de uso y aplica las reglas de negocio.
@Service
public class UserService {

    private final UserPort userPort;

    // Inyección de dependencias del repositorio.
    public UserService(UserPort userPort) {
        this.userPort = userPort;
    }

    // Obtiene todos los usuarios y los mapea a DTOs.
    @Transactional(readOnly = true)
    public List<UserDTO> getAllUsers() {
        return userPort.findAll().stream()
                .map(UserDTO::new)
                .collect(Collectors.toList());
    }

    // Añade un nuevo usuario a la base de datos.
    @Transactional
    public UserDTO addUser(User user) {
        User savedUser = userPort.save(user);
        return new UserDTO(savedUser);
    }

    // Cambia el plan de un usuario existente.
    // Los datos de campos de planes superiores se retienen en la base de datos
    // incluso si el usuario baja a un plan inferior. La visibilidad es controlada
    // por el UserDTO al construir la respuesta de la API.
    @Transactional
    public Optional<UserDTO> changeUserPlan(Long userId, PlanType newPlan) {
        return userPort.findById(userId)
                .map(user -> {
                    user.setPlan(newPlan);
                    userPort.save(user);
                    return new UserDTO(user);
                });
    }

    // NUEVO MÉTODO: Actualiza los datos de perfil de un usuario.
    @Transactional
    public Optional<UserDTO> updateUserProfile(Long userId, UpdateUserRequest request) {
        return userPort.findById(userId)
                .map(user -> {
                    // Actualiza solo los campos que no son nulos en la petición.
                    // Esto permite actualizaciones parciales (PATCH-like behavior with PUT).
                    if (request.getName() != null) {
                        user.setName(request.getName());
                    }
                    if (request.getEmail() != null) {
                        user.setEmail(request.getEmail());
                    }
                    if (request.getPhone() != null) {
                        user.setPhone(request.getPhone());
                    }
                    if (request.getAddress() != null) {
                        user.setAddress(request.getAddress());
                    }
                    if (request.getCompanyId() != null) {
                        user.setCompanyId(request.getCompanyId());
                    }
                    if (request.getEmployeeCount() != null) {
                        user.setEmployeeCount(request.getEmployeeCount());
                    }

                    // Guarda el usuario actualizado en la base de datos
                    User updatedUser = userPort.save(user);
                    return new UserDTO(updatedUser);
                });
    }

    // Obtiene los detalles de un usuario, incluyendo campos accesibles y
    // funcionalidades.
    @Transactional(readOnly = true)
    public Optional<UserDTO> getUserDetails(Long userId) {
        return userPort.findById(userId).map(UserDTO::new);
    }
}

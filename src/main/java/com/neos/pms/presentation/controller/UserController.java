package com.neos.pms.presentation.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.neos.pms.application.port.in.UserUseCase;
import com.neos.pms.presentation.dto.UserRequestDTO;
import com.neos.pms.presentation.mapper.UserMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.neos.pms.presentation.dto.UpdateUserDTO;
import com.neos.pms.presentation.dto.UserDTO;
import com.neos.pms.application.service.UserService;
import com.neos.pms.domain.model.PlanType;
import com.neos.pms.domain.model.User;

// Controlador REST que expone los endpoints para la gestión de usuarios y planes.
// @RestController combina @Controller y @ResponseBody para construir APIs RESTful.
// @RequestMapping("/api/users") define el prefijo de la URL para todos los métodos de este controlador.
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserUseCase userUseCase;
    private final UserMapper userMapper;

    // Inyección de dependencias del servicio de usuarios.
    public UserController(UserUseCase userUseCase, UserMapper userMapper) {
        this.userUseCase = userUseCase;
        this.userMapper = userMapper;
    }

    // Endpoint para obtener todos los usuarios.
    // GET /api/users
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        try {

            List<UserDTO> users = userUseCase.getAllUsers().stream()
                    .map(userMapper::toDto)
                    .collect(Collectors.toList());

            return ResponseEntity.ok(users);// Retorna 200 OK con la lista de usuarios

        }catch (IllegalArgumentException ex){
            return ResponseEntity.badRequest().body(null);
        }
    }

    // Endpoint para agregar un nuevo usuario.
    // POST /api/users
    @PostMapping
    public ResponseEntity<UserDTO> addUser(@RequestBody UserRequestDTO request) {
        try {

            User user = userMapper.toEntity(request);
            // Aquí se puede añadir validación de entrada antes de pasar al servicio.
            User saved = userUseCase.addUser(user);
            // Retorna 201 Created y el usuario recién creado.
            return new ResponseEntity<>(userMapper.toDto(saved), HttpStatus.CREATED);

        } catch (IllegalArgumentException ex){
            return ResponseEntity.badRequest().body(null);
        }

    }

    // Endpoint para cambiar el plan de un usuario.
    // PUT /api/users/{id}/change-plan
    // El cuerpo de la petición espera un JSON como {"newPlan": "PREMIUM"}
    @PutMapping("/{id}/change-plan")
    public ResponseEntity<UserDTO> changeUserPlan(@PathVariable Long id, @RequestBody Map<String, String> payload) {

        String planStr = payload.get("newPlan");
        if(planStr == null || planStr.trim().isEmpty()){
            // Validamos que el cliente no mande un campo vacio -> 400 Bad request
            return ResponseEntity.badRequest().build();
        }

        try {
            // Convierte el String del payload a un enum PlanType.
            PlanType newPlan = PlanType.valueOf(planStr.trim().toUpperCase());
            return userUseCase.changeUserPlan(id, newPlan)
                    .map(userMapper::toDto)
                    .map(ResponseEntity::ok) // Si el usuario se encuentra y actualiza, retorna 200 OK
                    .orElseGet(() -> ResponseEntity.notFound().build()); // Si el usuario no se encuentra, retorna 404
                                                                         // Not Found
        } catch (IllegalArgumentException e) {
            // Maneja el caso de que el plan enviado no sea válido
            return ResponseEntity.badRequest().build(); // Retorna 400 Bad Request
        }
    }

    // ENDPOINT Actualiza los datos de perfil de un usuario.
    // PUT /api/users/{id}/profile
    @PutMapping("/{id}/profile")
    public ResponseEntity<UserDTO> updateUserProfile(@PathVariable Long id, @RequestBody UpdateUserDTO request) {
        // Convierte el DTO a un objeto User Parcial
        User updatedData = userMapper.toEntityFromUpdateDto(request);
        return userUseCase.updateUserProfile(id, updatedData)
                .map(userMapper::toDto)
                .map(ResponseEntity::ok) // Si el usuario se encuentra y actualiza, retorna 200 OK
                .orElseGet(() -> ResponseEntity.notFound().build()); // Si el usuario no se encuentra, retorna 404 Not
                                                                     // Found
    }

    // Endpoint para obtener los detalles de un usuario, incluyendo campos
    // accesibles y funcionalidades.
    // GET /api/users/{id}/details
    @GetMapping("/{id}/details")
    public ResponseEntity<UserDTO> getUserDetails(@PathVariable Long id) {
        return userUseCase.getUserDetails(id)
                .map(userMapper::toDto)
                .map(ResponseEntity::ok)           // Usuario encontrado → 200 OK
                .orElseGet(() -> ResponseEntity.notFound().build()); // Usuario no existe → 404
    }
}

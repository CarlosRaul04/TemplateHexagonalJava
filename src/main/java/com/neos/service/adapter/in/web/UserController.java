package com.neos.service.adapter.in.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.neos.service.application.UpdateUserRequest;
import com.neos.service.application.UserDTO;
import com.neos.service.application.service.UserService;
import com.neos.service.domain.PlanType;
import com.neos.service.domain.User;

// Controlador REST que expone los endpoints para la gestión de usuarios y planes.
// @RestController combina @Controller y @ResponseBody para construir APIs RESTful.
// @RequestMapping("/api/users") define el prefijo de la URL para todos los métodos de este controlador.
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    // Inyección de dependencias del servicio de usuarios.
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Endpoint para obtener todos los usuarios.
    // GET /api/users
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<UserDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(users); // Retorna 200 OK con la lista de usuarios
    }

    // Endpoint para agregar un nuevo usuario.
    // POST /api/users
    @PostMapping
    public ResponseEntity<UserDTO> addUser(@RequestBody User user) {
        // Aquí se puede añadir validación de entrada antes de pasar al servicio.
        UserDTO newUser = userService.addUser(user);
        // Retorna 201 Created y el usuario recién creado.
        return new ResponseEntity<>(newUser, HttpStatus.CREATED);
    }

    // Endpoint para cambiar el plan de un usuario.
    // PUT /api/users/{id}/change-plan
    // El cuerpo de la petición espera un JSON como {"newPlan": "PREMIUM"}
    @PutMapping("/{id}/change-plan")
    public ResponseEntity<UserDTO> changeUserPlan(@PathVariable Long id, @RequestBody Map<String, String> payload) {
        try {
            // Convierte el String del payload a un enum PlanType.
            PlanType newPlan = PlanType.valueOf(payload.get("newPlan").toUpperCase());
            return userService.changeUserPlan(id, newPlan)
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
    public ResponseEntity<UserDTO> updateUserProfile(@PathVariable Long id, @RequestBody UpdateUserRequest request) {
        return userService.updateUserProfile(id, request)
                .map(ResponseEntity::ok) // Si el usuario se encuentra y actualiza, retorna 200 OK
                .orElseGet(() -> ResponseEntity.notFound().build()); // Si el usuario no se encuentra, retorna 404 Not
                                                                     // Found
    }

    // Endpoint para obtener los detalles de un usuario, incluyendo campos
    // accesibles y funcionalidades.
    // GET /api/users/{id}/details
    @GetMapping("/{id}/details")
    public ResponseEntity<UserDTO> getUserDetails(@PathVariable Long id) {
        return userService.getUserDetails(id)
                .map(ResponseEntity::ok) // Si el usuario se encuentra, retorna 200 OK con los detalles
                .orElseGet(() -> ResponseEntity.notFound().build()); // Si el usuario no se encuentra, retorna 404 Not
                                                                     // Found
    }
}

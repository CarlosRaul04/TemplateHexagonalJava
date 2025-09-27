package com.neos.pms.application.service;

import com.neos.pms.application.port.out.UserPort;
import com.neos.pms.domain.model.PlanType;
import com.neos.pms.domain.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserPort userPort;

    @InjectMocks
    private UserService userService;

    @Test
    void testGetAllUsers() {
        User u1 = new User(); u1.setId(1L); u1.setName("Carlos");
        User u2 = new User(); u2.setId(2L); u2.setName("Maria");
        when(userPort.findAll()).thenReturn(Arrays.asList(u1, u2));

        List<User> users = userService.getAllUsers();

        assertEquals(2, users.size());
        verify(userPort, times(1)).findAll();
    }

    @Test
    void testAddUser() {
        User u = new User(); u.setId(1L); u.setName("Carlos");
        when(userPort.save(u)).thenReturn(u);

        User saved = userService.addUser(u);

        assertNotNull(saved);
        assertEquals("Carlos", saved.getName());
        verify(userPort).save(u);
    }

    @Test
    void testChangeUserPlan_UserExists() {
        User u = new User(); u.setId(1L); u.setPlan(PlanType.BASIC);
        when(userPort.findById(1L)).thenReturn(Optional.of(u));
        when(userPort.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        Optional<User> result = userService.changeUserPlan(1L, PlanType.ENTERPRISE);

        assertTrue(result.isPresent());
        assertEquals(PlanType.ENTERPRISE, result.get().getPlan());
        verify(userPort).save(u);
    }

    @Test
    void testChangeUserPlan_UserNotFound() {
        when(userPort.findById(99L)).thenReturn(Optional.empty());

        Optional<User> result = userService.changeUserPlan(99L, PlanType.BASIC);

        assertFalse(result.isPresent());
        verify(userPort, never()).save(any());
    }

    @Test
    void testUpdateUserProfile_PartialUpdate() {
        User existing = new User(); existing.setId(1L); existing.setName("Carlos");
        User update = new User(); update.setEmail("nuevo@correo.com");

        when(userPort.findById(1L)).thenReturn(Optional.of(existing));
        when(userPort.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        Optional<User> result = userService.updateUserProfile(1L, update);

        assertTrue(result.isPresent());
        assertEquals("nuevo@correo.com", result.get().getEmail());
        assertEquals("Carlos", result.get().getName()); // no sobreescribió el name
    }

    @Test
    void testGetUserDetails_Found() {
        User u = new User(); u.setId(1L); u.setName("Carlos");
        when(userPort.findById(1L)).thenReturn(Optional.of(u));

        Optional<User> result = userService.getUserDetails(1L);

        assertTrue(result.isPresent());
        assertEquals("Carlos", result.get().getName());
    }

    @Test
    void testGetUserDetails_NotFound() {
        when(userPort.findById(2L)).thenReturn(Optional.empty());

        Optional<User> result = userService.getUserDetails(2L);

        assertFalse(result.isPresent());
    }
}

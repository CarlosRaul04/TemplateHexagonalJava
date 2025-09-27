package com.neos.pms.presentation.mapper;

import com.neos.pms.domain.model.PlanType;
import com.neos.pms.domain.model.User;
import com.neos.pms.presentation.dto.UserDTO;
import com.neos.pms.presentation.dto.UserRequestDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.*;

class UserMapperTest {

    private UserMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(UserMapper.class);
    }

    @Test
    void testToEntityFromRequestDTO() {
        UserRequestDTO req = new UserRequestDTO();
        req.setName("Carlos");
        req.setEmail("carlos@mail.com");
        req.setPlan("premium");

        User user = mapper.toEntity(req);

        assertNotNull(user);
        assertEquals("Carlos", user.getName());
        assertEquals("carlos@mail.com", user.getEmail());
        assertEquals(PlanType.PREMIUM, user.getPlan());
    }

    @Test
    void testParsePlanOrThrow_Valid() {
        assertEquals(PlanType.BASIC, mapper.parsePlanOrThrow("basic"));
        assertEquals(PlanType.PREMIUM, mapper.parsePlanOrThrow("PREMIUM"));
    }

    @Test
    void testParsePlanOrThrow_Invalid() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> mapper.parsePlanOrThrow("gold")
        );
        assertTrue(ex.getMessage().contains("Plan inválido"));
    }

    @Test
    void testSafeLength() {
        assertEquals(0, mapper.safeLength(null));
        assertEquals(2, mapper.safeLength(new String[]{"a", "b"}));
    }

    @Test
    void testEnrichUserDTO_WithEnterprisePlan() {
        User user = new User();
        user.setName("Carlos");
        user.setPhone("12345");
        user.setAddress("Lima");
        user.setCompanyId("NEOS");
        user.setEmployeeCount(50);
        user.setPlan(PlanType.ENTERPRISE); // ya trae arrays predefinidos

        UserDTO dto = mapper.toDto(user);

        assertNotNull(dto);
        assertEquals("12345", dto.getPhone());
        assertEquals("Lima", dto.getAddress());
        assertEquals("NEOS", dto.getCompanyId());
        assertEquals(50, dto.getEmployeeCount());
        assertTrue(dto.getAccessibleFields().length > 3);
        assertTrue(dto.getAvailableFeatures().length > 0);
    }

    @Test
    void testEnrichUserDTO_NullPlan() {
        User user = new User();
        user.setName("Carlos");

        UserDTO dto = mapper.toDto(user);

        assertNotNull(dto);
        assertNull(dto.getPhone());
        assertNull(dto.getAddress());
        assertEquals(0, dto.getAccessibleFields().length);
    }
}

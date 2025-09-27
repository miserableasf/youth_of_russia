package net.tommyhellwriter.demo;


import net.tommyhellwriter.demo.DTO.UserDto;
import net.tommyhellwriter.demo.repository.RoleRepository;
import net.tommyhellwriter.demo.repository.UserRepository;
import net.tommyhellwriter.demo.service.RoleService;
import net.tommyhellwriter.demo.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private RoleService roleService;

    @InjectMocks
    private UserService userService;

    private Role testRole;
    private User testUser;

    @BeforeEach
    void setUp() {
        testRole = new Role();
        testRole.setId(1L);
        testRole.setName(RoleType.UNIVERSITY_STUDENT.getCode());
        testRole.setDisplayName(RoleType.UNIVERSITY_STUDENT.getDisplayName());

        testUser = User.builder()
                .id(1L)
                .firstName("Иван")
                .lastName("Иванов")
                .birthDate(LocalDate.of(2000, 1, 1))
                .email("ivan@example.com")
                .role(testRole)
                .active(true)
                .build();
    }

    @Test
    void testGetUserById() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));

        Optional<User> result = userService.getUserById(1L);

        assertTrue(result.isPresent());
        assertEquals("Иван", result.get().getFirstName());
    }

    @Test
    void testCreateUser() {
        UserDto userDto = UserDto.builder()
                .firstName("Петр")
                .lastName("Петров")
                .birthDate(LocalDate.of(2001, 1, 1))
                .email("petr@example.com")
                .roleId(1L)
                .build();

        when(roleRepository.findById(1L)).thenReturn(Optional.of(testRole));
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        User result = userService.createUser(userDto);

        assertNotNull(result);
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testFilterUsers() {
        UserFilterRequest filterRequest = UserFilterRequest.builder()
                .firstName("Иван")
                .build();

        when(userRepository.findAll()).thenReturn(List.of(testUser));

        List<User> result = userService.filterUsers(filterRequest);

        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
    }
}
package net.tommyhellwriter.demo.service;


import lombok.RequiredArgsConstructor;
import net.tommyhellwriter.demo.DTO.RoleDto;
import net.tommyhellwriter.demo.Role;
import net.tommyhellwriter.demo.RoleType;
import net.tommyhellwriter.demo.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleService {

    private final RoleRepository roleRepository;

    @PostConstruct
    public void initDefaultRoles() {
        for (RoleType roleType : RoleType.values()) {
            if (!roleRepository.findByName(roleType.getCode()).isPresent()) {
                Role role = Role.builder()
                        .name(roleType.getCode())
                        .displayName(roleType.getDisplayName())
                        .description("Автоматически созданная роль: " + roleType.getDisplayName())
                        .build();
                roleRepository.save(role);
            }
        }
    }

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    public List<Role> getActiveRoles() {
        return roleRepository.findByActiveTrue();
    }

    public Optional<Role> getRoleById(Long id) {
        return roleRepository.findById(id);
    }

    public Optional<Role> getRoleByName(String name) {
        return roleRepository.findByName(name);
    }

    public Role createRole(RoleDto roleDto) {
        Role role = Role.builder()
                .name(roleDto.getName())
                .displayName(roleDto.getDisplayName())
                .description(roleDto.getDescription())
                .build();
        return roleRepository.save(role);
    }

    public Role updateRole(Long id, RoleDto roleDto) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Роль не найдена"));

        role.setName(roleDto.getName());
        role.setDisplayName(roleDto.getDisplayName());
        role.setDescription(roleDto.getDescription());

        return roleRepository.save(role);
    }

    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }

    public List<Role> searchRoles(String searchTerm) {
        return roleRepository.searchByDisplayName(searchTerm);
    }
}
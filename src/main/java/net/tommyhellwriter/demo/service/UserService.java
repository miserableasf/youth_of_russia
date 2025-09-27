package net.tommyhellwriter.demo.service;

import lombok.RequiredArgsConstructor;
import net.tommyhellwriter.demo.DTO.UserDto;
import net.tommyhellwriter.demo.Role;
import net.tommyhellwriter.demo.User;
import net.tommyhellwriter.demo.UserFilterRequest;
import net.tommyhellwriter.demo.repository.RoleRepository;
import net.tommyhellwriter.demo.repository.UserRepository;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.criteria.Predicate;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final RoleService roleService;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> getActiveUsers() {
        return userRepository.findByActiveTrue();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public List<User> getUsersByRole(String roleName) {
        return userRepository.findByRoleName(roleName);
    }

    public List<User> filterUsers(UserFilterRequest filterRequest) {
        Specification<User> spec = buildSpecification(filterRequest);
        return userRepository.findAll(spec);
    }

    public User createUser(UserDto userDto) {
        Role role = roleRepository.findById(userDto.getRoleId())
                .orElseThrow(() -> new RuntimeException("Роль не найдена"));

        User user = User.builder()
                .firstName(userDto.getFirstName())
                .lastName(userDto.getLastName())
                .patronymic(userDto.getPatronymic())
                .birthDate(userDto.getBirthDate())
                .email(userDto.getEmail())
                .phone(userDto.getPhone())
                .role(role)
                .additionalInfo(userDto.getAdditionalInfo())
                .active(userDto.getActive() != null ? userDto.getActive() : true)
                .build();

        return userRepository.save(user);
    }

    public User updateUser(Long id, UserDto userDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        Role role = roleRepository.findById(userDto.getRoleId())
                .orElseThrow(() -> new RuntimeException("Роль не найдена"));

        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setPatronymic(userDto.getPatronymic());
        user.setBirthDate(userDto.getBirthDate());
        user.setEmail(userDto.getEmail());
        user.setPhone(userDto.getPhone());
        user.setRole(role);
        user.setAdditionalInfo(userDto.getAdditionalInfo());

        if (userDto.getActive() != null) {
            user.setActive(userDto.getActive());
        }

        return userRepository.save(user);
    }

    public void deactivateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        user.setActive(false);
        userRepository.save(user);
    }

    public void activateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        user.setActive(true);
        userRepository.save(user);
    }

    public long countUsersByRole(String roleName) {
        return userRepository.countByRoleName(roleName);
    }

    private Specification<User> buildSpecification(UserFilterRequest filterRequest) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filterRequest.getRoleIds() != null && !filterRequest.getRoleIds().isEmpty()) {
                predicates.add(root.get("role").get("id").in(filterRequest.getRoleIds()));
            }

            if (filterRequest.getFirstName() != null && !filterRequest.getFirstName().isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("firstName")),
                        "%" + filterRequest.getFirstName().toLowerCase() + "%"
                ));
            }

            if (filterRequest.getLastName() != null && !filterRequest.getLastName().isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("lastName")),
                        "%" + filterRequest.getLastName().toLowerCase() + "%"
                ));
            }

            if (filterRequest.getMinAge() != null) {
                LocalDate maxBirthDate = LocalDate.now().minusYears(filterRequest.getMinAge());
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("birthDate"), maxBirthDate));
            }

            if (filterRequest.getMaxAge() != null) {
                LocalDate minBirthDate = LocalDate.now().minusYears(filterRequest.getMaxAge() + 1L);
                predicates.add(criteriaBuilder.greaterThan(root.get("birthDate"), minBirthDate));
            }

            if (filterRequest.getActive() != null) {
                predicates.add(criteriaBuilder.equal(root.get("active"), filterRequest.getActive()));
            }

            if (filterRequest.getSearchTerm() != null && !filterRequest.getSearchTerm().isEmpty()) {
                String searchTerm = "%" + filterRequest.getSearchTerm().toLowerCase() + "%";
                Predicate firstNamePredicate = criteriaBuilder.like(criteriaBuilder.lower(root.get("firstName")), searchTerm);
                Predicate lastNamePredicate = criteriaBuilder.like(criteriaBuilder.lower(root.get("lastName")), searchTerm);
                Predicate emailPredicate = criteriaBuilder.like(criteriaBuilder.lower(root.get("email")), searchTerm);
                predicates.add(criteriaBuilder.or(firstNamePredicate, lastNamePredicate, emailPredicate));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    public UserDto convertToDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .patronymic(user.getPatronymic())
                .birthDate(user.getBirthDate())
                .email(user.getEmail())
                .phone(user.getPhone())
                .roleId(user.getRole().getId())
                .roleName(user.getRole().getName())
                .roleDisplayName(user.getRole().getDisplayName())
                .additionalInfo(user.getAdditionalInfo())
                .age(user.getAge())
                .active(user.getActive())
                .build();
    }
}
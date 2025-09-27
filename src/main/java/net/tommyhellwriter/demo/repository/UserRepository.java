package net.tommyhellwriter.demo.repository;

import net.tommyhellwriter.demo.Role;
import net.tommyhellwriter.demo.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {

    List<User> findByRole(Role role);

    List<User> findByRoleName(String roleName);

    List<User> findByActiveTrue();

    @Query("SELECT u FROM User u WHERE u.role.name = :roleName AND u.birthDate BETWEEN :startDate AND :endDate")
    List<User> findByRoleAndBirthDateBetween(@Param("roleName") String roleName,
                                             @Param("startDate") LocalDate startDate,
                                             @Param("endDate") LocalDate endDate);

    @Query("SELECT COUNT(u) FROM User u WHERE u.role.name = :roleName")
    Long countByRoleName(String roleName);

    boolean existsByEmail(String email);
}
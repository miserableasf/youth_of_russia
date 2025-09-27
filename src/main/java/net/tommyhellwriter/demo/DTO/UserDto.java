package net.tommyhellwriter.demo.DTO;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    private Long id;

    @NotBlank
    @Size(min = 2, max = 50)
    private String firstName;

    @NotBlank
    @Size(min = 2, max = 50)
    private String lastName;

    @Size(max = 50)
    private String patronymic;

    @Past
    private LocalDate birthDate;

    @Email
    private String email;

    @Pattern(regexp = "\\+7\\d{10}")
    private String phone;

    @NotNull
    private Long roleId;

    private String roleName;
    private String roleDisplayName;

    @Size(max = 200)
    private String additionalInfo;

    private Integer age;
    private Boolean active;
}
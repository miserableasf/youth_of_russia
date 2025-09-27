package net.tommyhellwriter.demo.DTO;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleDto {
    private Long id;
    private String name;
    private String displayName;
    private String description;
    private Boolean active;
}
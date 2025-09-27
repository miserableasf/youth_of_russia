package net.tommyhellwriter.demo;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserFilterRequest {
    private List<Long> roleIds;
    private String firstName;
    private String lastName;
    private Integer minAge;
    private Integer maxAge;
    private Boolean active;
    private String searchTerm;
}
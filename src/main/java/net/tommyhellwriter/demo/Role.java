package net.tommyhellwriter.demo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 50)
    private String name;

    @Column(length = 100)
    private String description;

    @Column(name = "display_name", nullable = false, length = 50)
    private String displayName;

    // Add the 'active' field here
    @Column(nullable = false) // Assuming 'active' cannot be null
    private boolean active = true; // Default to true, or adjust as per your business logic

    public Role(String name, String displayName, String description) {
        this.name = name;
        this.displayName = displayName;
        this.description = description;
        this.active = true; // Initialize active when using this constructor
    }
}
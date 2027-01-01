package fr.iamdamba.admin4stream.entities;

import fr.iamdamba.admin4stream.enums.RoleEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.json.JSONObject;

import java.time.LocalDateTime;

/**
 * Represented a team member
 */
@Entity
@Table(name = "members")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MemberEntity {
    /**
     * Id of the member
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Username of a member
     */
    @Column(name = "mem_username", nullable = false, unique = true)
    private String username;

    /**
     * First name of the member
     */
    @Column(name = "mem_first_name")
    private String firstName;
    /**
     * Last name of the member
     */
    @Column(name = "mem_last_name")
    private String lastName;
    /**
     * Email of the member
     */
    @Column(name = "mem_email", nullable = false, unique = true)
    private String email;
    /**
     * Password of the member
     */
    @Column(name = "mem_password", nullable = false)
    private String password;
    /**
     * Role of the member
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "mem_role", nullable = false)
    private RoleEnum role;

    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private LocalDateTime createdAt;

    // ----------------------
    // To String
    // ----------------------
    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("firstName", firstName);
        json.put("lastName", lastName);
        json.put("email", email);
        json.put("password", password);
        json.put("role", role);

        return json.toString();
    }
}

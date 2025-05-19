package fr.iamdamba.admin4stream.entities;

import fr.iamdamba.admin4stream.enums.RoleEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * Represented a team member
 */
@Entity
@Table(name = "members")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Member implements UserDetails {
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
    @Column(name = "mem_firstName")
    private String firstName;
    /**
     * Last name of the member
     */
    @Column(name = "mem_lastName")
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
    @Enumerated
    @Column(name = "mem_role", nullable = false)
    @Value("SUBSCRIBER")
    private RoleEnum role;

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

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}

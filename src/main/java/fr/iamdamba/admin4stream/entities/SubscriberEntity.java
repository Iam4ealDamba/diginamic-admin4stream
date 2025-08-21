package fr.iamdamba.admin4stream.entities;

import fr.iamdamba.admin4stream.enums.RoleEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

@Entity
@Table(name = "subscribers")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SubscriberEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "sub_username", nullable = false, unique = true)
    private String username;
    @Column(name = "sub_firstName")
    private String firstName;
    @Column(name = "sub_lastName")
    private String lastName;
    @Column(name = "sub_email", nullable = false, unique = true)
    private String email;
    @Column(name = "sub_password", nullable = false)
    private String password;
    @Column(name = "sub_avatar")
    private String avatar;
    @Enumerated(EnumType.STRING)
    @Column(name = "sub_role", nullable = false)
    private RoleEnum role = RoleEnum.SUBSCRIBER;

    // ----------------------
    // To String
    // ----------------------
    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("username", username);
        json.put("email", email);
        json.put("password", password);
        json.put("role", role);
        json.put("avatar", avatar);
        json.put("firstName", firstName);
        json.put("lastName", lastName);
        return json.toString();
    }
}

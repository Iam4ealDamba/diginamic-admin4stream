package fr.iamdamba.admin4stream.dtos.auth;

import lombok.*;
import org.json.JSONObject;

/**
 * Handle login request body
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthLoginDto {
    /**
     * username of the user
     */
    private String username;

    /**
     * password of the user
     */
    private String password;


    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("username", username);
        json.put("password", password);
        return json.toString();
    }
}

package fr.iamdamba.admin4stream.dtos.auth;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.json.JSONObject;

/**
 * Handle login request body
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AuthLoginDto {

    private String username;
    private String password;


    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("username", username);
        json.put("password", password);
        return json.toString();
    }
}

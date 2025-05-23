package fr.iamdamba.admin4stream.dtos.subscribers;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubscriberCreateDto {
    private String username;
    private String email;
    private String password;

    // ----------------------
    // ToString
    // ----------------------
    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("username", username);
        json.put("email", email);
        json.put("password", password);
        return json.toString();
    }
}

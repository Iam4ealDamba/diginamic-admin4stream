package fr.iamdamba.admin4stream.dtos.subscribers;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SubscriberCreateDto {
    private String username;
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String avatar = "https://placehold.co/100x100";
    private String role = "SUB";

    // ----------------------
    // ToString
    // ----------------------
    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("username", username);
        json.put("email", email);
        json.put("password", password);
        json.put("firstName", firstName);
        json.put("lastName", lastName);
        json.put("avatar", avatar);
        json.put("role", role);
        return json.toString();
    }
}

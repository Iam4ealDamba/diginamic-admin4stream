package fr.iamdamba.admin4stream.dtos.subscribers;

import fr.iamdamba.admin4stream.entities.SubscriberEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubscriberOneDto {
    private Long id;
    private String username;
    private String email;
    private String role;
    private String avatar;
    private String firstName;
    private String lastName;

    // ----------------------
    // ToString
    // ----------------------

    /**
     * return json object of subscriber
     *
     * @return
     */
    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("username", username);
        json.put("email", email);
        json.put("avatar", avatar);
        json.put("firstName", firstName);
        json.put("lastName", lastName);
        json.put("role", role);
        return json.toString();
    }

    // ----------------------
    // Build
    // ----------------------

    /**
     * build subscriber one dto from subscriber entity
     *
     * @param subscriber
     * @return
     */
    public static SubscriberOneDto build(SubscriberEntity subscriber) {
        return new SubscriberOneDto(subscriber.getId(), subscriber.getUsername(), subscriber.getEmail(), subscriber.getRole().getName(), subscriber.getAvatar(), subscriber.getFirstName(), subscriber.getLastName());
    }
}

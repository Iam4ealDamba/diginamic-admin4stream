package fr.iamdamba.admin4stream.dtos.subscribers;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubscriberUpdateDto {
    private String username;
    private String email;
    private String password;
}

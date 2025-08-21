package fr.iamdamba.admin4stream.dtos.members;

import fr.iamdamba.admin4stream.entities.MemberEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemberOneDTO {
    private Long id;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String role;

    // ----------------------
    // toString
    // ----------------------

    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("username", username);
        json.put("firstName", firstName);
        json.put("lastName", lastName);
        json.put("email", email);
        json.put("role", role);

        return json.toString();
    }

    // ----------------------
    // Builder
    // ----------------------
    public static MemberOneDTO build(MemberEntity memberEntity) {
        MemberOneDTO memberOneDTOOut = new MemberOneDTO();
        memberOneDTOOut.setId(memberEntity.getId());
        memberOneDTOOut.setUsername(memberEntity.getUsername());
        memberOneDTOOut.setFirstName(memberEntity.getFirstName());
        memberOneDTOOut.setLastName(memberEntity.getLastName());
        memberOneDTOOut.setEmail(memberEntity.getEmail());
        memberOneDTOOut.setRole(memberEntity.getRole().getName());
        return memberOneDTOOut;
    }
}

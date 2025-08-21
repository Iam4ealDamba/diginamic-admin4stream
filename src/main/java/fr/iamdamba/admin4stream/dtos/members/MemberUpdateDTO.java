package fr.iamdamba.admin4stream.dtos.members;

import fr.iamdamba.admin4stream.entities.MemberEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemberUpdateDTO {
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String role;

    // ----------------------
    // To String
    // ----------------------
    @Override
    public String toString() {
        JSONObject json = new JSONObject();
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
    public static MemberUpdateDTO build(MemberEntity memberEntity) {
        MemberUpdateDTO memberOneDTOOut = new MemberUpdateDTO();
        memberOneDTOOut.setUsername(memberEntity.getUsername());
        memberOneDTOOut.setFirstName(memberEntity.getFirstName());
        memberOneDTOOut.setLastName(memberEntity.getLastName());
        memberOneDTOOut.setEmail(memberEntity.getEmail());
        memberOneDTOOut.setRole(memberEntity.getRole().getName());
        return memberOneDTOOut;
    }
}

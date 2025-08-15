package fr.iamdamba.admin4stream.dtos.members;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MemberCreateDTO {
    private String username;
    private String password;
    private String role;
    private String firstName;
    private String lastName;
    private String email;

}

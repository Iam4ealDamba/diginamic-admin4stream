package fr.iamdamba.admin4stream.dtos.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Handle register request body
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthRegisterDto {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String email;
    private String role = "MEMBER";
}

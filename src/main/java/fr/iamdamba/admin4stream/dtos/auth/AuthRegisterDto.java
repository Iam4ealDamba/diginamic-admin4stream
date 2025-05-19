package fr.iamdamba.admin4stream.dtos.auth;

/**
 * Handle register request body
 */
public class AuthRegisterDto {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String email;
    private String role = "member";

    public AuthRegisterDto() {
    }

    public AuthRegisterDto(String username, String password, String firstName, String lastName, String email) {
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // ----------------------
    // Getters
    // ----------------------

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    // ----------------------
    // Setters
    // ----------------------

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

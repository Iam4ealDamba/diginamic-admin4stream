package fr.iamdamba.admin4stream.dtos.members;

import fr.iamdamba.admin4stream.entities.Member;
import org.json.JSONObject;

public class MemberOneDTO {
    private Long id;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String role;

    // ----------------------
    // Getters
    // ----------------------
    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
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
    public void setId(Long id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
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

    public void setRole(String role) {
        this.role = role;
    }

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
    public static MemberOneDTO build(Member member) {
        MemberOneDTO memberOneDTOOut = new MemberOneDTO();
        memberOneDTOOut.setId(member.getId());
        memberOneDTOOut.setUsername(member.getUsername());
        memberOneDTOOut.setFirstName(member.getFirstName());
        memberOneDTOOut.setLastName(member.getLastName());
        memberOneDTOOut.setEmail(member.getEmail());
        memberOneDTOOut.setRole(member.getRole().getName());
        return memberOneDTOOut;
    }
}

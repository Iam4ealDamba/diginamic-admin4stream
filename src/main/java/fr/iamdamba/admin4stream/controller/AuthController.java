package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.dtos.auth.AuthLoginDto;
import fr.iamdamba.admin4stream.dtos.auth.AuthRegisterDto;
import fr.iamdamba.admin4stream.dtos.members.MemberOneDTO;
import fr.iamdamba.admin4stream.dtos.members.MemberPasswordUpdateDTO;
import fr.iamdamba.admin4stream.dtos.members.MemberUpdateDTO;
import fr.iamdamba.admin4stream.models.ResponseModel;
import fr.iamdamba.admin4stream.services.AuthService;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    protected final Log logger = LogFactory.getLog(this.getClass());

    /**
     * Test method
     *
     * @return
     */
    @GetMapping("/me")
    public ResponseEntity me() {
        try {
            JSONObject json = new JSONObject();
            MemberOneDTO member = authService.getCurrentUser();

            if (member != null) {
                json.put("user", member);
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", json.toMap()));
            }

            return ResponseEntity.status(401).body(new ResponseModel(401, "Unauthorized", null));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * Test method
     *
     * @return
     */
    @GetMapping("/refresh")
    public ResponseEntity refresh(@RequestHeader("Authorization") String oldToken) {
        try {
            JSONObject json = new JSONObject();
            String token = authService.refreshToken(oldToken.substring(7));

            if (token != null) {
                json.put("token", token);
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", json.toMap()));
            }

            return ResponseEntity.status(401).body(new ResponseModel(401, "Unauthorized", null));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * Login a user with username and password
     */
    @PostMapping("/login")
    public ResponseEntity login(@RequestBody AuthLoginDto login) {
        try {
            JSONObject json = new JSONObject();
            String token = authService.login(login);

            if (token != null) {
                json.put("token", token);
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", json.toMap()));
            }

            json.put("token", StringUtils.EMPTY);
            return ResponseEntity.status(401).body(new ResponseModel(401, "Unauthorized", json.toMap()));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * Register a new user
     */
    @PostMapping("/register")
    public ResponseEntity register(@RequestBody AuthRegisterDto register) {
        try {
            JSONObject json = new JSONObject();
            String result = authService.register(register);

            if (result == null) {
                json.put("result", "Erreur: la requête a échoué");
                return ResponseEntity.status(401).body(new ResponseModel(401, "Unauthorized", json.toMap()));
            }

            json.put("result", result);
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", json.toMap()));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * Update the member profile if connected
     */
    @GetMapping("/update-profile/{id}")
    public ResponseEntity updateProfile(@PathVariable Long id, @RequestBody MemberUpdateDTO update) {
        try {
            MemberOneDTO member = authService.getCurrentUser();

            if (member != null) {
                if (member.getId() != id)
                    return ResponseEntity.status(401).body(new ResponseModel(401, "Unauthorized", null));

                Optional<MemberOneDTO> updatedMember = Optional.ofNullable(authService.updateProfile(id, update));

                if (updatedMember.isPresent()) {
                    return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", updatedMember.get()));
                } else {
                    return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(new ResponseModel(400, "Member not found", null));
                }
            }

            return ResponseEntity.status(401).body(new ResponseModel(401, "Unauthorized", null));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * Update the user password
     */
    @PutMapping("/update-password/{id}")
    public ResponseEntity updatePassword(@PathVariable Long id, @RequestBody MemberPasswordUpdateDTO passwordDTO) {
        try {
            logger.info("Updating password for member with id: " + id);
            logger.info("New password: " + passwordDTO.getPassword());
            Optional<MemberOneDTO> member = Optional.ofNullable(authService.updatePassword(id, passwordDTO));
            if (member.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", member.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Membre non trouvé / mot de passe incorrect", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }
}

package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.dtos.auth.AuthLoginDto;
import fr.iamdamba.admin4stream.dtos.auth.AuthRegisterDto;
import fr.iamdamba.admin4stream.dtos.members.MemberOneDTO;
import fr.iamdamba.admin4stream.models.ResponseModel;
import fr.iamdamba.admin4stream.services.AuthService;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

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
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    /**
     * Test method
     *
     * @return
     */
    @GetMapping("/refresh")
    public String admin(@RequestHeader("Authorization") String oldToken) {
        try {
            JSONObject json = new JSONObject();
            String token = authService.refreshToken(oldToken.substring(7));

            if (token != null) {
                json.put("token", token);
                return json.toString();
            }

            return json.toString();
        } catch (Exception e) {
            return e.getMessage();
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
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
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
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }
}

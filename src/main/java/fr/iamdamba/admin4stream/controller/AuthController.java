package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.dtos.auth.AuthLoginDto;
import fr.iamdamba.admin4stream.dtos.auth.AuthRegisterDto;
import fr.iamdamba.admin4stream.models.ResponseModel;
import fr.iamdamba.admin4stream.services.AuthService;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    /**
     * Login a user with username and password
     */
    @PostMapping("/login")
    public ResponseEntity login(@RequestBody AuthLoginDto login) {
        JSONObject json = new JSONObject();
        String token = authService.login(login);

        if (token != null) {
            json.put("token", token);
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", json.toMap()));
        }

        json.put("token", StringUtils.EMPTY);
        return ResponseEntity.status(401).body(new ResponseModel(401, "Unauthorized", json.toMap()));
    }

    /**
     * Register a new user
     */
    @PostMapping("/register")
    public ResponseEntity register(@RequestBody AuthRegisterDto register) {
        JSONObject json = new JSONObject();
        String token = authService.register(register);

        if (token == null) {
            json.put("token", StringUtils.EMPTY);
            return ResponseEntity.status(401).body(new ResponseModel(401, "Unauthorized", json.toMap()));
        }

        json.put("token", token);
        return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", json.toMap()));
    }
}

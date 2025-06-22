package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.config.jwt.JwtGenerator;
import fr.iamdamba.admin4stream.dtos.auth.AuthLoginDto;
import fr.iamdamba.admin4stream.dtos.auth.AuthRegisterDto;
import fr.iamdamba.admin4stream.dtos.members.MemberOneDTO;
import fr.iamdamba.admin4stream.entities.MemberEntity;
import fr.iamdamba.admin4stream.enums.RoleEnum;
import fr.iamdamba.admin4stream.repositories.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private JWTService jwtService;

    @Autowired
    private MemberService memberService;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    JwtGenerator jwtGenerator;

    /**
     * Get the current user
     *
     * @return the current user
     */
    public MemberOneDTO getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            return memberService.findByName(auth.getName());
        }
        return null;
    }

    /**
     * Login with email and password
     *
     * @param loginDto - the dto to login
     */
    public String login(AuthLoginDto loginDto) {
        Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(auth);
        String token = jwtGenerator.generateToken(auth);
        return token;
    }

    /**
     * Register with email and password
     *
     * @param register - the dto to register a new user
     */
    public String register(AuthRegisterDto register) {
        if (memberRepository.existsByUsername(register.getUsername())) {
            return null;
        }

        // Else no member was found
        MemberEntity newUser = new MemberEntity();
        newUser.setUsername(register.getUsername());
        newUser.setFirstName(register.getFirstName());
        newUser.setLastName(register.getLastName());
        newUser.setEmail(register.getEmail());
        newUser.setPassword(passwordEncoder.encode(register.getPassword()));
        newUser.setRole(RoleEnum.valueOf(register.getRole()));

        MemberEntity savedUser = memberRepository.save(newUser);
        MemberOneDTO memberOneDTO = MemberOneDTO.build(savedUser);
        memberService.saveToMeiliSearch(memberOneDTO);

        return "Successfully register";
    }

    /**
     * Refresh token by generating a new JWT
     */
    public String refreshToken(String oldToken) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            return jwtService.refreshToken(oldToken);
        }
        return "";
    }
}

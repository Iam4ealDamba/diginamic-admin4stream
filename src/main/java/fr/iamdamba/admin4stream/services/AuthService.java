package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.dtos.auth.AuthLoginDto;
import fr.iamdamba.admin4stream.dtos.auth.AuthRegisterDto;
import fr.iamdamba.admin4stream.entities.Member;
import fr.iamdamba.admin4stream.enums.RoleEnum;
import fr.iamdamba.admin4stream.repositories.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.Optional;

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

    /**
     * Login with email and password
     *
     * @param loginDto - the dto to login
     */
    public String login(AuthLoginDto loginDto) {
        Optional<Member> user = Optional.ofNullable(memberRepository.findByEmail(loginDto.getUsername()));

        if (user.isEmpty()) {
            return null;
        }

        Boolean pwdMatch = passwordEncoder.matches(loginDto.getPassword(), user.get().getPassword());
        if (!pwdMatch) {
            return null;
        }

        Authentication authResult = authManager
                .authenticate(new UsernamePasswordAuthenticationToken(loginDto.getUsername(), pwdMatch));

        if (!authResult.isAuthenticated()) {
            return null;
        } else {
            return jwtService.generateToken(memberService.loadUserByUsername(user.get().getEmail()),
                    user.get().getRole().getName());
        }
    }

    /**
     * Register with email and password
     *
     * @param register - the dto to register a new user
     */
    public String register(AuthRegisterDto register) {
        Optional<Member> user = Optional.ofNullable(memberRepository.findByUsername(register.getUsername()));

        if (user.isPresent()) {
            return null;
        }

        RoleEnum[] list = RoleEnum.values();
        for (RoleEnum role : list) {
            System.out.println(role.getName());
        }

        String hash = passwordEncoder.encode(register.getPassword());
        RoleEnum mem_role = RoleEnum.valueOf(register.getRole());

        Member newUser = new Member();
        newUser.setUsername(register.getUsername());
        newUser.setFirstName(register.getFirstName());
        newUser.setLastName(register.getLastName());
        newUser.setEmail(register.getEmail());
        newUser.setPassword(hash);
        newUser.setRole(mem_role);
        memberRepository.save(newUser);

        String token = jwtService.generateToken(memberService.loadUserByUsername(newUser.getUsername()), mem_role.getName());
        System.out.println(token);
        return token;
    }

    /**
     * Refresh token by generating a new JWT
     *
     * @param oldToken - the token to refresh
     */
    public String refreshToken(String oldToken) {
        Boolean isTokenValid = jwtService.isTokenExpirationValid(oldToken);
        if (!isTokenValid) {
            return null;
        }
        return jwtService.refreshToken(oldToken);
    }
}

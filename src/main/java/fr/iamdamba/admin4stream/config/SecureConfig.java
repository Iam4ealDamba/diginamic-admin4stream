package fr.iamdamba.admin4stream.config;

import fr.iamdamba.admin4stream.config.jwt.JwtAuthEntrypoint;
import fr.iamdamba.admin4stream.config.jwt.JwtAuthFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.Map;

@Configuration
@EnableMethodSecurity
public class SecureConfig {
    @Autowired
    CustomUserDetailsService customUserDetailsService;
    @Autowired
    JwtAuthEntrypoint jwtAuthEntrypoint;

    private static final Map<String, String> ROLES = Map.of(
            "ADMIN", "ADMIN",
            "MEMBER", "MEMBER",
            "SUBSCRIBER", "SUBSCRIBER"
    );

    private static final String[] WHITELIST =  {
            "/swagger-ui.html",
            "/swagger-ui/**",
            "/v3/api-docs/**",
            "/actuator/**",
            "/api/auth/login",
            "/api/auth/register",
            "/api/auth/refresh"
    };

    private static final String[] AUTH_MATCHERS = {
            // ------ Auth ------
            "/api/auth/me",
            "/api/auth/refresh",
            "/api/auth/update-profile/{id}",
            "/api/auth/update-password/{id}",
            // ------ Episode ------
            "/api/episodes/**",
            // ------ Genre ------
            "/api/genres/**",
            // ------ Member ------
            "/api/members",
            "/api/members/search",
            // ------ Movie ------
            "/api/movies/**",
            // ------ Season ------
            "/api/seasons/**",
            // ------ Show ------
            "/api/shows/**",
            // ------ Subscriber ------
            "/api/subscribers/**",
    };

    private static final String[] ADMIN_MATCHERS = {
            "/api/auth/update-password/{id}",
    };

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .cors(Customizer.withDefaults()) // Plugin cors first
                .csrf((csrf) -> csrf.disable()) // Disable csrf next
                .exceptionHandling((exception) -> exception.authenticationEntryPoint(jwtAuthEntrypoint))
                .sessionManagement((session) -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // |||||| Allow route for all ||||||
                        .requestMatchers(WHITELIST).permitAll()
                        // |||||| Allow route for Admin and Member ||||||
                        .requestMatchers(AUTH_MATCHERS).hasAnyRole(ROLES.get("ADMIN"), ROLES.get("MEMBER"))
                        // |||||| Allow route for Admin only ||||||
                        .requestMatchers(HttpMethod.GET, "/api/members/{id}").hasRole(ROLES.get("ADMIN"))
                        .requestMatchers(HttpMethod.PUT, "/api/members/{id}").hasRole(ROLES.get("ADMIN"))
                        .requestMatchers(HttpMethod.DELETE, "/api/members/{id}").hasRole(ROLES.get("ADMIN"))
                        // |||||| Allow route for Member only ||||||
                        .requestMatchers(HttpMethod.GET, "/api/members/{id}").hasRole(ROLES.get("MEMBER"))
                        // |||||| Allow route for Auth ||||||
                        .anyRequest().authenticated())
                .addFilterBefore(jwtAuthFilter(), UsernamePasswordAuthenticationFilter.class)
                .build();
    }


    /**
     * User details service
     */
    @Bean
    public UserDetailsService userDetailsService() {
        return customUserDetailsService;
    }

    /**
     * Authentication provider to use with authentication manager
     */
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService());
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    /**
     * Authentication manager
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return new ProviderManager(authenticationProvider());
    }

    /**
     * Password encoder
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * JWT authentication filter
     */
    @Bean
    public JwtAuthFilter jwtAuthFilter() {
        return new JwtAuthFilter();
    }
}

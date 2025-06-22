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

    private static final String[] WHITELIST = {
            "/api/auth/login",
            "/api/auth/register"
    };

    private static final String[] AUTH_MATCHERS = {
            "/api/genres/**",
            "/api/members/**",
            "/api/movies/**",
            "/api/shows/**",
            "/api/subscribers/**",
            "/api/seasons/**",
            "/api/episodes/**",
    };

    private static final String[] MEMBER_MATCHERS = {
            "/api/genres/**",
            "/api/movies/**",
            "/api/shows/**",
            "/api/subscribers/**",
            "/api/seasons/**",
            "/api/episodes/**",
    };

    private static final String[] ADMIN_MATCHERS = {
            "/api/genres/**",
            "/api/members/**",
            "/api/movies/**",
            "/api/shows/**",
            "/api/subscribers/**",
            "/api/seasons/**",
            "/api/episodes/**",
    };

    private static final String[] SUB_MATCHERS_GET = {
            "/api/movies",
            "/api/movies/{id}",
            "/api/shows",
            "/api/shows/{id}",
            "/api/genres",
            "/api/genres/{id}",
    };
    private static final String[] SUB_MATCHERS_POST = {
            "/api/movies/search",
            "/api/shows/search",
            "/api/members/search",
            "/api/subscribers/search",
            "/api/seasons/search",
            "/api/episodes/search",
    };

    private static final String[] SUB_MATCHERS_PUT = {};

    private static final String[] SUB_MATCHERS_DELETE = {};

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .cors(Customizer.withDefaults()) // Plugin cors first
                .csrf((csrf) -> csrf.disable()) // Disable csrf next
                .exceptionHandling((exception) -> exception.authenticationEntryPoint(jwtAuthEntrypoint))
                .sessionManagement((session) -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(WHITELIST).permitAll()
                        .requestMatchers(AUTH_MATCHERS).permitAll()
                        // |||||| Allow route for Admin ||||||
                        .requestMatchers(ADMIN_MATCHERS).hasRole(ROLES.get("ADMIN"))
                        // |||||| Allow route for member ||||||
                        .requestMatchers(MEMBER_MATCHERS).hasRole(
                                ROLES.get("MEMBER"))
                        // |||||| Allow route for subscriber ||||||
                        .requestMatchers(HttpMethod.GET, SUB_MATCHERS_GET).hasRole(
                                ROLES.get("SUBSCRIBER"))
                        .requestMatchers(HttpMethod.POST, SUB_MATCHERS_POST).hasRole(
                                ROLES.get("SUBSCRIBER"))
                        .requestMatchers(HttpMethod.PUT, SUB_MATCHERS_PUT).hasRole(
                                ROLES.get("SUBSCRIBER"))
                        .requestMatchers(HttpMethod.DELETE, SUB_MATCHERS_DELETE).hasRole(
                                ROLES.get("SUBSCRIBER"))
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

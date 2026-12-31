package fr.iamdamba.admin4stream.initializer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import fr.iamdamba.admin4stream.dtos.auth.AuthRegisterDto;
import fr.iamdamba.admin4stream.enums.RoleEnum;
import fr.iamdamba.admin4stream.repositories.MemberRepository;
import fr.iamdamba.admin4stream.services.AuthService;

@Profile("prod")
@Component
public class AdminInitializer implements CommandLineRunner {

    private static final Log logger = LogFactory.getLog(AdminInitializer.class);

    private final MemberRepository memberRepository;
    private final AuthService authService;

    private final String adminUsername;
    private final String adminEmail;
    private final String adminPassword;
    private final String adminFirstName;
    private final String adminLastName;

    public AdminInitializer(MemberRepository memberRepository, AuthService authService,
							@Value("${ADMIN_USERNAME:}") String adminUsername, @Value("${ADMIN_EMAIL:}") String adminEmail,
							@Value("${ADMIN_PASSWORD:}") String adminPassword,
							@Value("${ADMIN_FIRST_NAME:Admin}") String adminFirstName,
							@Value("${ADMIN_LAST_NAME:}") String adminLastName) {

        this.memberRepository = memberRepository;
        this.authService = authService;
        this.adminUsername = adminUsername;
        this.adminEmail = adminEmail;
        this.adminPassword = adminPassword;
        this.adminFirstName = adminFirstName;
        this.adminLastName = adminLastName;
    }

    @Override
    public void run(String... args) {
        logger.info("Checking production administrator account...");

        // Validate bootstrap configuration
        if (adminUsername.isBlank() || adminEmail.isBlank() || adminPassword.isBlank()) {
            throw new IllegalStateException(
                    "Production bootstrap configuration is missing. Set ADMIN_USERNAME, ADMIN_EMAIL and ADMIN_PASSWORD.");
        }

        if (adminPassword.length() < 12) {
            throw new IllegalStateException("ADMIN_PASSWORD must contain at least 12 characters.");
        }

        // Check whether the administrator already exists
        if (memberRepository.existsByUsername(adminUsername)) {
            logger.info("Production administrator already exists. No account was created.");
            return;
        }

        if (memberRepository.existsByEmail(adminEmail)) {
            throw new IllegalStateException("ADMIN_EMAIL is already used by another account.");
        }

        // Create the initial administrator
        AuthRegisterDto admin = AuthRegisterDto.builder().username(adminUsername).password(adminPassword)
                .firstName(adminFirstName).lastName(adminLastName).email(adminEmail).role(RoleEnum.ADMIN.name())
                .build();

        String registrationResult = authService.register(admin);

        if (registrationResult == null) {
            throw new IllegalStateException("Unable to create the production administrator account.");
        }

        logger.info("Production administrator account created successfully.");
    }
}
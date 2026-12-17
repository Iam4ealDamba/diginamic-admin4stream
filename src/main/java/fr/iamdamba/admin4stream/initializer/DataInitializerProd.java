package fr.iamdamba.admin4stream.initializer;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import fr.iamdamba.admin4stream.dtos.auth.AuthRegisterDto;
import fr.iamdamba.admin4stream.enums.RoleEnum;
import fr.iamdamba.admin4stream.repositories.MemberRepository;
import fr.iamdamba.admin4stream.services.AuthService;
import lombok.RequiredArgsConstructor;

@Profile("prod")
@Component
@RequiredArgsConstructor
public class DataInitializerProd implements CommandLineRunner {
	protected final Log logger = LogFactory.getLog(this.getClass());

	// -------------------------
	// Repositories
	// -------------------------
	private final MemberRepository memberRepository;

	// -------------------------
	// Services
	// -------------------------
	@Autowired
	private final AuthService authService;

	@Override
	public void run(String... args) throws Exception {
		// Initialize...
		logger.info("Initializing data...");

		// -------------------------
		// 2. Members
		// -------------------------
		if (memberRepository.count() == 0) {
			List<AuthRegisterDto> members = List.of(
					AuthRegisterDto.builder().username("admin").password("MyAdmin0!").firstName("Super")
							.lastName("Admin").email("admin@admin.com").role(RoleEnum.ADMIN.name()).build(),
					AuthRegisterDto.builder().username("member").password("MyMember0!").firstName("John")
							.lastName("Doe").email("member@member.com").role(RoleEnum.MEMBER.name()).build());

			for (AuthRegisterDto member : members) {
				try {
					authService.register(member);
				} catch (Exception e) {
					logger.error("Error registering member: " + member.getUsername());
				}
			}
		}

		logger.info("Data initialization completed.");
	}
}

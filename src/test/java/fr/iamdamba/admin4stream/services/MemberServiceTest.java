package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.dtos.auth.AuthLoginDto;
import fr.iamdamba.admin4stream.dtos.auth.AuthRegisterDto;
import fr.iamdamba.admin4stream.dtos.members.MemberOneDTO;
import fr.iamdamba.admin4stream.entities.MemberEntity;
import fr.iamdamba.admin4stream.repositories.MemberRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@ActiveProfiles("test")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Transactional
public class MemberServiceTest {
    @MockBean
    private MeiliSearchService meiliSearchService;

    @Autowired
    private MemberService memberService;

    @Autowired
    private AuthService authService;

    @Autowired
    private JWTService jwtService;

    @Autowired
    private MemberRepository memberRepository;

    @BeforeEach
    void setUp() {
        // Create mock member
        AuthRegisterDto dto = AuthRegisterDto.builder().username("testRoleAdmin").password("securepassword")
                .role("ADMIN").firstName("John").lastName("Doe").email("testroleadmin@test.test").build();
        AuthRegisterDto dto2 = AuthRegisterDto.builder().username("testRoleMember").password("securepassword")
                .role("MEMBER").firstName("John").lastName("Doe").email("testrolemember@test.test").build();

        // Save the member and get the saved member
        authService.register(dto);
        authService.register(dto2);
    }

    @Test
    @Order(1)
    void shouldGetAllMembers() {
        // Get all members
        List<MemberOneDTO> members = memberService.findAll();

        // Assert that the searched members are different from 0
        Assertions.assertEquals(2, members.size());
    }

    @Test
    @Order(2)
    void shouldNotExposePasswordInDto() {
        // Get the mock member
        Optional<MemberEntity> memberEntity = memberRepository.findByUsername("testRoleAdmin");
        if (memberEntity.isPresent()) {
            // Get the mock member with DTO
            MemberOneDTO member = MemberOneDTO.build(memberEntity.get());

            // Assert that the password field is not present in the DTO
            Assertions.assertFalse(Arrays.asList(member.getClass().getDeclaredFields()).stream()
                    .anyMatch(field -> field.getName().equals("password")));
        }
    }

    @Test
    @Order(3)
    void shouldGenerateJwtAfterLogin() {
        // Generate the mock auth member
        AuthLoginDto loginDto = AuthLoginDto.builder().username("testRoleAdmin").password("securepassword").build();

        // Create an admin member
        String token = authService.login(loginDto);

        // Assert that the token is not null
        Assertions.assertNotNull(token);

        // Assert that the token is valid
        Assertions.assertTrue(jwtService.isTokenExpirationValid(token));
    }

    @Test
    @Order(4)
    void shouldDeleteMember() {
        // Get the mock member
        Optional<MemberEntity> memberEntity1 = memberRepository.findByUsername("testRoleAdmin");

        if (memberEntity1.isPresent()) {
            MemberOneDTO member = MemberOneDTO.build(memberEntity1.get());
            // Delete the member
            memberService.delete(member.getId());

            // Get the deleted member
            MemberOneDTO deletedMember = memberService.findById(member.getId());

            // Assert that the deleted member is null
            Assertions.assertNull(deletedMember);
        }
    }

    @Test
    @Order(5)
    void shouldDeleteAllMembers() {
        // get all members previously created
        MemberEntity memberEntity2 = memberRepository.findByUsername("testRoleMember").get();

        // Delete all members
        memberService.delete(memberEntity2.getId());

        // Get the deleted members
        Optional<MemberEntity> deletedMember = memberRepository.findByUsername("testRoleMember");

        // Assert that the deleted members are null
        Assertions.assertFalse(deletedMember.isPresent());
    }
}

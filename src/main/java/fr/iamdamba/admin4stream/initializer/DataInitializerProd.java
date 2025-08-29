package fr.iamdamba.admin4stream.initializer;

import fr.iamdamba.admin4stream.dtos.auth.AuthRegisterDto;
import fr.iamdamba.admin4stream.dtos.episodes.EpisodeCreateDTO;
import fr.iamdamba.admin4stream.dtos.genres.GenreCreateDTO;
import fr.iamdamba.admin4stream.dtos.movies.MovieCreateDTO;
import fr.iamdamba.admin4stream.dtos.seasons.SeasonCreateDto;
import fr.iamdamba.admin4stream.dtos.seasons.SeasonOneDto;
import fr.iamdamba.admin4stream.dtos.shows.ShowCreateDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowOneDTO;
import fr.iamdamba.admin4stream.dtos.subscribers.SubscriberCreateDto;
import fr.iamdamba.admin4stream.entities.GenreEntity;
import fr.iamdamba.admin4stream.entities.MemberEntity;
import fr.iamdamba.admin4stream.entities.MovieEntity;
import fr.iamdamba.admin4stream.entities.SubscriberEntity;
import fr.iamdamba.admin4stream.enums.RoleEnum;
import fr.iamdamba.admin4stream.initializer.mock.MockDataFactory;
import fr.iamdamba.admin4stream.repositories.*;
import fr.iamdamba.admin4stream.services.*;
import lombok.RequiredArgsConstructor;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Profile("prod")
@Component
@RequiredArgsConstructor
public class DataInitializerProd implements CommandLineRunner {
    protected final Log logger = LogFactory.getLog(this.getClass());

    // -------------------------
    // Repositories
    // -------------------------
    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;
    private final ShowRepository showRepository;
    private final MemberRepository memberRepository;

    // -------------------------
    // Services
    // -------------------------
    @Autowired
    private final AuthService authService;
    @Autowired
    private final GenreService genreService;
    @Autowired
    private MeiliSearchService meiliSearchService;

    @Override
    public void run(String... args) throws Exception {
        logger.info("Initializing data...");

        // -------------------------
        // 0. Reset Database
        // -------------------------

        // Uncomment the following line to reset MeiliSearch
        if (movieRepository.count() == 0 && showRepository.count() == 0 && memberRepository.count() == 0) {
            List<String> indexes = List.of("movies", "shows", "members", "episodes", "seasons", "subscribers", "genres");
            meiliSearchService.resetIndexes(indexes);
            for (String index : indexes) {
                try {
                    switch (index) {
                        case "members":
                            meiliSearchService.createIndex(index, new String[]{"id", "email", "username"}, new String[]{"email", "username"});
                            break;
                        case "subscribers":
                            meiliSearchService.createIndex(index, new String[]{"id", "email", "username"}, new String[]{"email", "username"});
                            break;
                        case "episodes":
                            meiliSearchService.createIndex(index, new String[]{"id", "title", "rating"}, new String[]{"title"});
                            break;
                        case "seasons":
                            meiliSearchService.createIndex(index, new String[]{"id", "title"}, new String[]{"title"});
                            break;
                        case "genres":
                            meiliSearchService.createIndex(index, new String[]{"id", "name"}, new String[]{"name"});
                            break;
                        default:
                            meiliSearchService.createIndex(index, new String[]{"id", "title", "year", "rating"}, new String[]{"relatedGenres"});
                    }
                } catch (Exception e) {
                    logger.error("Error creating index: " + index);
                    logger.error(e.getMessage());
                }
            }
        }

        // -------------------------
        // 1. Genres de base
        // -------------------------
        if (genreRepository.count() == 0) {
            List<GenreCreateDTO> baseGenres = List.of(
                    GenreCreateDTO.builder().name("Action").build(),
                    GenreCreateDTO.builder().name("Comedy").build(),
                    GenreCreateDTO.builder().name("Drama").build()
            );

            for (GenreCreateDTO genre : baseGenres) {
                try {
                    genreService.save(genre);
                } catch (Exception e) {
                    logger.error("Error creating genre: " + genre.getName());
                }
            }
        }

        // -------------------------
        // 2. Members
        // -------------------------
        if (memberRepository.count() == 0) {
            List<AuthRegisterDto> members = List.of(
                    AuthRegisterDto.builder()
                            .username("admin")
                            .password("MyAdmin0!")
                            .firstName("Super")
                            .lastName("Admin")
                            .email("admin@admin.com")
                            .role(RoleEnum.ADMIN.name())
                            .build(),
                    AuthRegisterDto.builder()
                            .username("member")
                            .password("MyMember0!")
                            .firstName("John")
                            .lastName("Doe")
                            .email("member@member.com")
                            .role(RoleEnum.MEMBER.name())
                            .build()
            );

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

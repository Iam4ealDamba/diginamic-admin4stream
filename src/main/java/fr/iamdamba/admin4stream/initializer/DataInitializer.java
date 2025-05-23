package fr.iamdamba.admin4stream.initializer;

import fr.iamdamba.admin4stream.dtos.auth.AuthRegisterDto;
import fr.iamdamba.admin4stream.dtos.movies.MovieCreateDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowCreateDTO;
import fr.iamdamba.admin4stream.entities.*;
import fr.iamdamba.admin4stream.enums.RoleEnum;
import fr.iamdamba.admin4stream.initializer.mock.MockDataFactory;
import fr.iamdamba.admin4stream.repositories.*;
import fr.iamdamba.admin4stream.services.AuthService;
import fr.iamdamba.admin4stream.services.MeiliSearchService;
import fr.iamdamba.admin4stream.services.MovieService;
import fr.iamdamba.admin4stream.services.ShowService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Profile({"dev"})
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    protected final Log logger = LogFactory.getLog(this.getClass());

    // -------------------------
    // Repositories
    // -------------------------
    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;
    private final ShowRepository showRepository;
    private final SeasonRepository seasonRepository;
    private final EpisodeRepository episodeRepository;
    private final MemberRepository memberRepository;
    private final SubscriberRepository subscriberRepository;

    // -------------------------
    // Services
    // -------------------------
    @Autowired
    private final AuthService authService;
    @Autowired
    private final MovieService movieService;
    @Autowired
    private final ShowService showService;
    @Autowired
    private MeiliSearchService meiliSearchService;

    @Override
    public void run(String... args) throws Exception {
        // -------------------------
        // 0. Reset Database
        // -------------------------

        // Uncomment the following line to reset MeiliSearch
        if (movieRepository.count() == 0 && showRepository.count() == 0) {
            List<String> indexes = List.of("movies", "shows");
            meiliSearchService.resetIndexes();
            for (String index : indexes) {
                try {
                    meiliSearchService.createIndex(index);
                } catch (Exception e) {
                    logger.error("Error creating index: " + index);
                    logger.error(e.getMessage());
                }
            }
        }

        // -------------------------
        // 1. Genres
        // -------------------------
        if (genreRepository.count() == 0) {
            List<GenreEntity> genres = MockDataFactory.genreList();
            genreRepository.saveAll(genres);
        }

        List<GenreEntity> savedGenres = genreRepository.findAll();

        // -------------------------
        // 2. Movies
        // -------------------------
        if (movieRepository.count() == 0) {
            List<MovieEntity> movies = MockDataFactory.movieList(savedGenres);
            List<MovieCreateDTO> movieCreateDTOs = movies.stream().map(movie -> MovieCreateDTO.builder()
                    .title(movie.getTitle())
                    .description(movie.getDescription())
                    .duration(movie.getDuration())
                    .year(movie.getYear())
                    .rating(movie.getRating())
                    .image(movie.getImage())
                    .relatedGenres(movie.getRelatedGenreEntities())
                    .build()).toList();

            for (MovieCreateDTO movieCreateDTO : movieCreateDTOs) {
                try {
                    movieService.save(movieCreateDTO);
                } catch (Exception e) {
                    logger.error("Error creating movie: " + movieCreateDTO.getTitle());
                    logger.error(e.getMessage());
                }
            }
        }

        // -------------------------
        // 3. Shows, Seasons, Episodes
        // -------------------------
        if (showRepository.count() == 0) {

            List<ShowCreateDTO> showCreateDTOs = MockDataFactory.
                    showList(savedGenres).stream().map(show -> ShowCreateDTO.builder()
                            .title(show.getTitle())
                            .description(show.getDescription())
                            .duration(show.getDuration())
                            .year(show.getYear())
                            .rating(show.getRating())
                            .image(show.getImage())
                            .relatedGenres(show.getRelatedGenreEntities())
                            .build()).toList();

            for (ShowCreateDTO showCreateDTO : showCreateDTOs) {
                try {
                    showService.save(showCreateDTO);
                } catch (Exception e) {
                    logger.error("Error creating show: " + showCreateDTO.getTitle());
                    logger.error(e.getMessage());
                }
            }

            List<ShowEntity> shows = showRepository.findAll();
            List<SeasonEntity> allSeasons = new ArrayList<>();
            List<EpisodeEntity> allEpisodes = new ArrayList<>();

            for (ShowEntity show : shows) {
                List<SeasonEntity> seasons = MockDataFactory.seasonsForShow(show);
                seasonRepository.saveAll(seasons);
                allSeasons.addAll(seasons);

                for (SeasonEntity season : seasons) {
                    List<EpisodeEntity> episodes = MockDataFactory.episodesForSeason(season);
                    episodeRepository.saveAll(episodes);
                    allEpisodes.addAll(episodes);
                }
            }
        }

        // -------------------------
        // 4. Members
        // -------------------------
        if (memberRepository.count() == 0) {
            List<MemberEntity> members = List.of(
                    MockDataFactory.member("admin", RoleEnum.ADMIN),
                    MockDataFactory.member("manager", RoleEnum.MANAGER),
                    MockDataFactory.member("member", RoleEnum.MEMBER)
            );
//            memberRepository.saveAll(members);

            for (MemberEntity member : members) {
                AuthRegisterDto registerDto = new AuthRegisterDto();
                registerDto.setUsername(member.getUsername());
                registerDto.setPassword(member.getPassword());
                registerDto.setFirstName(member.getFirstName());
                registerDto.setLastName(member.getLastName());
                registerDto.setEmail(member.getEmail());
                registerDto.setRole(member.getRole().name());
                try {
                    authService.register(registerDto);
                } catch (Exception e) {
                    System.out.println("Error registering member: " + member.getUsername());
                }
            }
        }

        // -------------------------
        // 5. Subscribers
        // -------------------------
        if (subscriberRepository.count() == 0) {
            List<SubscriberEntity> subscribers = List.of(
                    MockDataFactory.subscriber("user1"),
                    MockDataFactory.subscriber("user2")
            );
            subscriberRepository.saveAll(subscribers);
        }
    }
}

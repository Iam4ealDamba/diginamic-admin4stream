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
import fr.iamdamba.admin4stream.entities.*;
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
    private final SeasonService seasonService;
    @Autowired
    private final EpisodeService episodeService;
    @Autowired
    private final SubscriberService subscriberService;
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
        if (movieRepository.count() == 0 && showRepository.count() == 0) {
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
        // 1. Genres
        // -------------------------
        if (genreRepository.count() == 0) {
            List<GenreEntity> genres = MockDataFactory.genreList();
            List<GenreCreateDTO> genresToCreate = genres.stream().map(genre -> GenreCreateDTO.builder().name(genre.getName()).build()).toList();

            for (GenreCreateDTO genreCreateDTO : genresToCreate) {
                try {
                    genreService.save(genreCreateDTO);
                } catch (Exception e) {
                    logger.error("Error creating genre: " + genreCreateDTO.getName());
                    logger.error(e.getMessage());
                }
            }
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

            List<ShowCreateDTO> showsToCreate = MockDataFactory.
                    showList(savedGenres).stream().map(show -> ShowCreateDTO.builder()
                            .title(show.getTitle())
                            .description(show.getDescription())
                            .duration(show.getDuration())
                            .year(show.getYear())
                            .rating(show.getRating())
                            .image(show.getImage())
                            .relatedGenres(show.getRelatedGenreEntities())
                            .build()).toList();

            List<ShowOneDTO> showsDtos = new ArrayList<>();

            // Create shows
            for (ShowCreateDTO showToCreate : showsToCreate) {
                try {
                    showsDtos.add(showService.save(showToCreate));
                } catch (Exception e) {
                    logger.error("Error creating show: " + showToCreate.getTitle());
                    logger.error(e.getMessage());
                }
            }


            for (ShowOneDTO showOne : showsDtos) {
                List<SeasonCreateDto> seasonsToCreate = MockDataFactory.seasonsForShow(showOne);

                List<SeasonOneDto> seasonsDtos = new ArrayList<>();

                // Create seasons
                for (SeasonCreateDto season : seasonsToCreate) {
                    try {
                        seasonsDtos.add(seasonService.save(season));
                    } catch (Exception e) {
                        logger.error("Error creating show: " + season.getTitle());
                        logger.error(e.getMessage());
                    }
                }


                for (SeasonOneDto seasonOne : seasonsDtos) {
                    List<EpisodeCreateDTO> episodesToCreate = MockDataFactory.episodesForSeason(seasonOne, showOne.getTitle());

                    // Create episodes
                    for (EpisodeCreateDTO episode : episodesToCreate) {
                        try {
                            episodeService.save(episode);
                        } catch (Exception e) {
                            logger.error("Error creating show: " + episode.getTitle());
                            logger.error(e.getMessage());
                        }
                    }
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
                    MockDataFactory.subscriber("user2"),
                    MockDataFactory.subscriber("user3"),
                    MockDataFactory.subscriber("user4"),
                    MockDataFactory.subscriber("user5")
            );

            for (SubscriberEntity subscriber : subscribers) {
                try {
                    SubscriberCreateDto subscriberCreateDto = SubscriberCreateDto.builder().username(subscriber.getUsername()).email(subscriber.getEmail()).password(subscriber.getPassword()).avatar(subscriber.getAvatar()).firstName(subscriber.getFirstName()).lastName(subscriber.getLastName()).lastName(subscriber.getLastName()).build();
                    subscriberService.save(subscriberCreateDto);
                } catch (Exception e) {
                    System.out.println("Error registering subscriber: " + subscriber.getUsername());
                }
            }
        }

        logger.info("Data initialization completed.");
    }
}

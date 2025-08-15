package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.dtos.movies.MovieCreateDTO;
import fr.iamdamba.admin4stream.dtos.movies.MovieOneDTO;
import fr.iamdamba.admin4stream.dtos.movies.MovieSearchDto;
import fr.iamdamba.admin4stream.entities.MovieEntity;
import fr.iamdamba.admin4stream.repositories.MovieRepository;
import jakarta.transaction.Transactional;
import org.json.JSONException;
import org.json.JSONObject;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Transactional
public class MovieServiceTest {
    @Autowired
    private MovieService movieService;

    @Autowired
    private MeiliSearchService meiliSearchService;

    @Autowired
    private MovieRepository movieRepository;

    @BeforeEach
    void setUp() throws Exception {
        // Get meilisearch index
        meiliSearchService.resetIndexes(List.of("movies"));

        // Reset the repository
        movieRepository.deleteAll();

        // Create mock movie
        MovieCreateDTO dto = MovieCreateDTO.builder().title("TestMovie").image("TestImage").year(2022).description("TestDescription").rating(5.0).duration(120).build();
        MovieCreateDTO dto2 = MovieCreateDTO.builder().title("TestMovie2").image("TestImage2").year(2023).description("TestDescription").rating(4.0).duration(120).build();
        MovieCreateDTO dto3 = MovieCreateDTO.builder().title("TestMovie3").image("TestImage3").year(2024).description("TestDescription").rating(3.0).duration(120).build();
        MovieCreateDTO dto4 = MovieCreateDTO.builder().title("TestMovie4").image("TestImage4").year(2025).description("TestDescription").rating(2.0).duration(120).build();

        // Save the movie and get the saved movie
        movieService.save(dto);
        movieService.save(dto2);
        movieService.save(dto3);
        movieService.save(dto4);
    }

    @Test
    @Order(1)
    void shouldNotBeEmpty() {
        // Save the movie and get the saved movie
        List<MovieOneDTO> savedMovies = movieService.findAll();

        // Assert that the saved movies are not empty
        Assertions.assertEquals(4, savedMovies.size());
    }

    @Test
    @Order(2)
    void shouldSearchMovies() throws JSONException {
        // Configure the search query
        MovieSearchDto searchDto = MovieSearchDto.builder().query("TestMovie").limit(10).offset(0).build();

        // Get the searched movies
        JSONObject searchedMovies = movieService.search(searchDto);

        MovieOneDTO movie = ((MovieOneDTO) searchedMovies.getJSONArray("hits").get(0));

        // Assert that the searched movies are not null
        Assertions.assertEquals("TestMovie", movie.getTitle());
    }

    @Test
    @Order(3)
    void shouldDeleteMovie() {
        // Save the movie and get the saved movie
        MovieOneDTO savedMovie = MovieOneDTO.build(movieRepository.findByTitle("TestMovie"));

        // Delete the movie
        movieService.delete(savedMovie.getId());

        // Get the deleted movie
        MovieEntity deletedMovie = movieRepository.findByTitle("TestMovie");

        // Assert that the deleted movie is null
        Assertions.assertNull(deletedMovie);
    }

    @Test
    @Order(4)
    void shouldDeleteAllMovies() {
        // Delete all movies
        movieRepository.deleteAll();

        // Verify the number of movies
        Assertions.assertEquals(0, movieRepository.count());
    }
}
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
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@ActiveProfiles("test")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Transactional
public class MovieServiceTest {
    @MockBean
    private MeiliSearchService meiliSearchService;

    @Autowired
    private MovieService movieService;

    @Autowired
    private MovieRepository movieRepository;

    @BeforeEach
    void setUp() throws Exception {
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
        Assertions.assertNotEquals(0, savedMovies.size());
    }

    @Test
    @Order(2)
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
    @Order(3)
    void shouldDeleteAllMovies() {
        // get all movies previously created
        MovieEntity movieEntity2 = movieRepository.findByTitle("TestMovie2");
        MovieEntity movieEntity3 = movieRepository.findByTitle("TestMovie3");
        MovieEntity movieEntity4 = movieRepository.findByTitle("TestMovie4");

        // Delete all movies
        movieService.delete(movieEntity2.getId());
        movieService.delete(movieEntity3.getId());
        movieService.delete(movieEntity4.getId());

        // get all movies previously deleted
        MovieEntity deletedMovie2 = movieRepository.findByTitle("TestMovie2");
        MovieEntity deletedMovie3 = movieRepository.findByTitle("TestMovie3");
        MovieEntity deletedMovie4 = movieRepository.findByTitle("TestMovie4");

        // Assert that the deleted movies are null
        Assertions.assertNull(deletedMovie2);
        Assertions.assertNull(deletedMovie3);
        Assertions.assertNull(deletedMovie4);
    }
}
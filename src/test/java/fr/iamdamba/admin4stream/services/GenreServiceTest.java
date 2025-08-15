package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.dtos.genres.GenreCreateDTO;
import fr.iamdamba.admin4stream.dtos.genres.GenreOneDTO;
import fr.iamdamba.admin4stream.dtos.genres.GenreUpdateDTO;
import fr.iamdamba.admin4stream.entities.GenreEntity;
import fr.iamdamba.admin4stream.repositories.GenreRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.TestPropertySource;

import java.util.List;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Transactional
public class GenreServiceTest {
    @Autowired
    private GenreRepository genreRepository;

    @Autowired
    private GenreService genreService;

    @BeforeEach
    public void setUp() {
        // Reset the repository
        genreRepository.deleteAll();

        // Create mock genre
        GenreCreateDTO dto = GenreCreateDTO.builder().name("TestGenre").build();
        GenreCreateDTO dto2 = GenreCreateDTO.builder().name("TestGenre2").build();
        GenreCreateDTO dto3 = GenreCreateDTO.builder().name("TestGenre3").build();
        GenreCreateDTO dto4 = GenreCreateDTO.builder().name("TestGenre4").build();

        // Save the genre and get the saved genre
        genreService.save(dto);
        genreService.save(dto2);
        genreService.save(dto3);
        genreService.save(dto4);
    }

    @Test
    @Order(1)
    void shouldNotBeEmpty() {
        // Save the genre and get the saved genre
        List<GenreOneDTO> savedGenres = genreService.findAll();


        // Assert that the saved genres are not empty
        Assertions.assertEquals(4, savedGenres.size());
    }

    @Test
    @Order(2)
    void shouldGetGenre() {
        // Get the genre and assert that it is not null
        GenreOneDTO genre = GenreOneDTO.build(genreRepository.findByName("TestGenre"));

        // Assert that the genre is not null
        Assertions.assertNotNull(genre);

        // Assert that the genre is the same as the saved genre
        Assertions.assertEquals("TestGenre", genre.getName());
    }

    @Test
    @Order(3)
    void shouldUpdateGenre() {
        // Save the genre and get the saved genre
        GenreOneDTO savedGenre = GenreOneDTO.build(genreRepository.findByName("TestGenre"));

        // Update the genre and get the updated genre
        GenreUpdateDTO dtoToUpdate = new GenreUpdateDTO();
        dtoToUpdate.setName("UpdatedGenre");

        // Update the genre and get the updated genre
        GenreOneDTO updatedGenre = genreService.update(savedGenre.getId(), dtoToUpdate);

        // Assert that the updated genre is not null
        Assertions.assertEquals("UpdatedGenre", updatedGenre.getName());
    }

    @Test
    @Order(4)
    void shouldDeleteGenre() {
        // Get all genres
        List<GenreOneDTO> genres = genreService.findAll();

        // Save the genre and get the saved genre
        GenreEntity savedGenre = genreRepository.findByName("TestGenre");

        // Delete the genre
        genreService.delete(savedGenre.getId());

        // Get the deleted genre
        GenreEntity deletedGenre = genreRepository.findByName("TestGenre");

        // Assert that the deleted genre is null
        Assertions.assertNull(deletedGenre);
    }

    @Test
    @Order(5)
    void shouldDeleteAllGenres() {
        // Delete all genres
        genreRepository.deleteAll();

        // Verify the number of genres
        Assertions.assertEquals(0, genreRepository.count());
    }
}

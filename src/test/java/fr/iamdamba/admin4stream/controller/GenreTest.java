package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.entities.GenreEntity;
import fr.iamdamba.admin4stream.repositories.GenreRepository;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class GenreTest {
    @Autowired
    private GenreRepository genreRepository;

    protected final Log logger = LogFactory.getLog(this.getClass());

    @BeforeEach
    public void setUp() {
        // Create a new GenreController instance for each test
        genreRepository.deleteAll();
    }

    /**
     * Getting all genres should return an empty list
     */
    @Test
    public void getAllShouldBeEmpty() {
        // Act
        List<GenreEntity> expected = List.of();
        List<GenreEntity> actual = genreRepository.findAll();

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    /**
     * Getting all genres should return a list of genres
     */
    @Test
    public void expectedAndActualShouldBeTrue() {
        // Act
        GenreEntity genre1 = new GenreEntity();
        GenreEntity genre2 = new GenreEntity();
        genre1.setName("Action");
        genre2.setName("Drama");

        genreRepository.save(genre1);
        genreRepository.save(genre2);

        List<GenreEntity> expected = List.of(genre1, genre2);

        List<GenreEntity> actual = genreRepository.findAll();

        // Assert
        Assertions.assertTrue(expected.toString().equals(actual.toString()));
    }

    /**
     * Deleting all genres should return an empty list
     */
    @Test
    public void getAllShouldBeEmptyAfterDeletion() {
        // Act
        GenreEntity genre1 = new GenreEntity();
        GenreEntity genre2 = new GenreEntity();
        genre1.setName("Action");
        genre2.setName("Drama");

        genreRepository.save(genre1);
        genreRepository.save(genre2);

        logger.debug("Before Deletion: " + genreRepository.findAll().stream().map(GenreEntity::getName).toList());

        genreRepository.deleteAll();

        List<GenreEntity> expected = List.of();
        List<GenreEntity> actual = genreRepository.findAll();

        // Assert
        Assertions.assertEquals(expected, actual);
    }
}

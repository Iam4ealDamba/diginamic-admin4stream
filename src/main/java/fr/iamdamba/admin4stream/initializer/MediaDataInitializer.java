package fr.iamdamba.admin4stream.initializer;

import fr.iamdamba.admin4stream.dtos.genres.GenreCreateDTO;
import fr.iamdamba.admin4stream.dtos.movies.MovieCreateDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowCreateDTO;
import fr.iamdamba.admin4stream.entities.GenreEntity;
import fr.iamdamba.admin4stream.initializer.mock.MockDataFactory;
import fr.iamdamba.admin4stream.repositories.GenreRepository;
import fr.iamdamba.admin4stream.repositories.MovieRepository;
import fr.iamdamba.admin4stream.repositories.ShowRepository;
import fr.iamdamba.admin4stream.services.GenreService;
import fr.iamdamba.admin4stream.services.MovieService;
import fr.iamdamba.admin4stream.services.ShowService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("local-seed")
@RequiredArgsConstructor

public class MediaDataInitializer implements CommandLineRunner {
    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;
    private final ShowRepository showRepository;
    private final GenreService genreService;
    private final MovieService movieService;
    private final ShowService showService;

    @Override
    public void run(String... args) throws Exception {
        List<GenreEntity> genreList;
        if (genreRepository.count() == 0) {
            MockDataFactory.genreList().forEach(genre -> {
                GenreCreateDTO createDto = new GenreCreateDTO(genre.getName());
                genreService.save(createDto);
            });
        }
        // Fetch genre from findAll service
        genreList = genreRepository.findAll();

        if (movieRepository.count() == 0) {
            MockDataFactory.movieList(genreList).forEach(movie -> {
                MovieCreateDTO movieDto = new MovieCreateDTO(movie.getTitle(), movie.getDescription(), movie.getDuration(),
                        movie.getYear(), movie.getRating(), movie.getImage(), movie.getRelatedGenreEntities());
                movieService.save(movieDto);
            });
        }

        if (showRepository.count() == 0) {
            MockDataFactory.showList(genreList).forEach(show -> {
                ShowCreateDTO createDTO = new ShowCreateDTO(show.getTitle(), show.getDescription(), show.getDuration(), show.getYear(),
                        show.getRating(), show.getImage(), show.getRelatedGenreEntities());
                showService.save(createDTO);
            });
        }
    }
}

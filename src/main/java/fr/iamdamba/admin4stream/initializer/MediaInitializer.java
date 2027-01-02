package fr.iamdamba.admin4stream.initializer;

import fr.iamdamba.admin4stream.dtos.episodes.EpisodeCreateDTO;
import fr.iamdamba.admin4stream.dtos.genres.GenreCreateDTO;
import fr.iamdamba.admin4stream.dtos.movies.MovieCreateDTO;
import fr.iamdamba.admin4stream.dtos.seasons.SeasonCreateDto;
import fr.iamdamba.admin4stream.dtos.seasons.SeasonOneDto;
import fr.iamdamba.admin4stream.dtos.shows.ShowCreateDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowOneDTO;
import fr.iamdamba.admin4stream.entities.GenreEntity;
import fr.iamdamba.admin4stream.entities.SeasonEntity;
import fr.iamdamba.admin4stream.entities.ShowEntity;
import fr.iamdamba.admin4stream.initializer.mock.MockDataFactory;
import fr.iamdamba.admin4stream.repositories.*;
import fr.iamdamba.admin4stream.services.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Profile("prod")
@Component
@RequiredArgsConstructor
public class MediaInitializer implements CommandLineRunner {
    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;
    private final ShowRepository showRepository;
    private final SeasonRepository seasonRepository;
    private final EpisodeRepository episodeRepository;

    private final GenreService genreService;
    private final MovieService movieService;
    private final ShowService showService;
    private final SeasonService seasonService;
    private final EpisodeService episodeService;

    @Override
    @Transactional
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

        List<ShowEntity> showList;
        if (showRepository.count() == 0) {
            // create shows
            MockDataFactory.showList(genreList).forEach(show -> {
                ShowCreateDTO createDTO = new ShowCreateDTO(show.getTitle(), show.getDescription(), show.getDuration(), show.getYear(),
                        show.getRating(), show.getImage(), show.getRelatedGenreEntities());
                showService.save(createDTO);
            });
        }
        showList = showRepository.findAll();

        showList.forEach(show -> {
            List<SeasonEntity> seasonList;
            ShowOneDTO showOneDTO = ShowOneDTO.build(show);

            if (seasonRepository.countByShowEntity_Id(showOneDTO.getId()) == 0) {
                // Create seasons
                try {
                    MockDataFactory.seasonsForShow(showOneDTO).forEach(seasonDto -> {
                        SeasonCreateDto createDto = new SeasonCreateDto(seasonDto.getNumber(), seasonDto.getTitle(), seasonDto.getDescription(), seasonDto.getShow());
                        seasonService.save(createDto);
                    });
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            seasonList = seasonRepository.findAllByShowEntity_Id(showOneDTO.getId());
            seasonList.forEach(season -> {
                SeasonOneDto seasonOneDto = SeasonOneDto.build(season);

                if (episodeRepository.countBySeasonEntity_Id(seasonOneDto.getId()) == 0) {
                    // Create episodes
                    try {
                        MockDataFactory.episodesForSeason(seasonOneDto, showOneDTO.getTitle()).forEach(episode -> {
                            EpisodeCreateDTO createDTO = new EpisodeCreateDTO(
                                    episode.getTitle(),
                                    episode.getDescription(),
                                    episode.getNumber(),
                                    episode.getDuration(),
                                    episode.getYear(),
                                    episode.getRating(),
                                    episode.getImage(),
                                    episode.getSeason());
                            episodeService.save(createDTO);
                        });
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
        });
    }
}

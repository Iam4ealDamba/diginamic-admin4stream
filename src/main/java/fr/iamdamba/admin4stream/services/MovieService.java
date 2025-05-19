package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.dtos.movies.MovieCreateDTO;
import fr.iamdamba.admin4stream.dtos.movies.MovieOneDTO;
import fr.iamdamba.admin4stream.dtos.movies.MovieUpdateDTO;
import fr.iamdamba.admin4stream.entities.Movie;
import fr.iamdamba.admin4stream.repositories.MovieRepository;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService implements ServiceInterface<MovieOneDTO, MovieCreateDTO, MovieUpdateDTO, Long> {
    @Autowired
    private MovieRepository movieRepository;

    /**
     * @param newEntity
     * @return
     */
    @Override
    public MovieOneDTO save(MovieCreateDTO newEntity) {
        Optional<Movie> movie = movieRepository.findAll().stream().filter(m -> m.getTitle().equals(newEntity.getTitle())).findAny();

        if (movie.isPresent()) {
            return null;
        } else {
            Movie movieEntity = new Movie();
            movieEntity.setTitle(newEntity.getTitle());
            movieEntity.setDescription(newEntity.getDescription());
            movieEntity.setDuration(newEntity.getDuration());
            movieEntity.setYear(newEntity.getYear());
            movieEntity.setRating(newEntity.getRating());
            movieEntity.setImage(newEntity.getImage());
            movieRepository.save(movieEntity);

            return MovieOneDTO.build(movieEntity);
        }
    }

    /**
     * @return
     */
    @Override
    public List<MovieOneDTO> findAll() {
        return movieRepository.findAll().stream().map(MovieOneDTO::build).toList();
    }

    /**
     * @param id
     * @return
     */
    @Override
    public MovieOneDTO findById(Long id) {
        Optional<Movie> movie = movieRepository.findById(id);
        if (movie.isPresent()) {
            return MovieOneDTO.build(movie.get());
        } else {
            return null;
        }
    }

    /**
     * @param id
     * @param newEntity
     * @return
     */
    @Override
    public MovieOneDTO update(Long id, MovieUpdateDTO newEntity) {
        Optional<Movie> movie = movieRepository.findById(id);
        if (movie.isPresent()) {
            Movie movieEntity = movie.get();
            movieEntity.setTitle(newEntity.getTitle());
            movieEntity.setDescription(newEntity.getDescription());
            movieEntity.setDuration(newEntity.getDuration());
            movieEntity.setYear(newEntity.getYear());
            movieEntity.setRating(newEntity.getRating());
            movieEntity.setImage(newEntity.getImage());
            movieRepository.save(movieEntity);

            return MovieOneDTO.build(movieEntity);
        } else {
            return null;
        }
    }

    /**
     * @param id
     * @return
     */
    @Override
    public MovieOneDTO delete(Long id) {
        Optional<Movie> movie = movieRepository.findById(id);
        if (movie.isPresent()) {
            movieRepository.delete(movie.get());
            return MovieOneDTO.build(movie.get());
        } else {
            return null;
        }
    }
}


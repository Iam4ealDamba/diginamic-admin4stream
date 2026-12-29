package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.controller.interfaces.ControllerInterface;
import fr.iamdamba.admin4stream.dtos.genres.GenreOneDTO;
import fr.iamdamba.admin4stream.dtos.movies.*;
import fr.iamdamba.admin4stream.dtos.movies.projection.MovieSearchProjection;
import fr.iamdamba.admin4stream.models.ResponseModel;
import fr.iamdamba.admin4stream.services.MovieService;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/movies")
public class MovieController implements ControllerInterface<MovieCreateDTO, MovieUpdateDTO> {
    @Autowired
    private MovieService movieService;

    protected final Log logger = LogFactory.getLog(this.getClass());

    @PostMapping("/search")
    public ResponseEntity search(@RequestBody MovieSearchDto searchDto) {
        try {
            List<MovieSearchProjection> result = movieService.search(searchDto);
            if (result != null) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", result));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(404, "Movie not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    /**
     * @return
     */
    @Override
    @GetMapping
    public ResponseEntity all() {
        try {
            List<MovieOneDTO> movies = movieService.findAll();
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", movies));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }


    /**
     * @param id
     * @return
     */
    @Override
    @GetMapping("/{id}")
    public ResponseEntity one(@PathVariable Long id) {
        try {
            Optional<MovieOneDTO> movie = Optional.ofNullable(movieService.findById(id));

            if (movie.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", movie.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Movie not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    /**
     * @param movieCreateDTO
     * @re }turn
     */
    @Override
    @PostMapping()
    public ResponseEntity create(@RequestBody MovieCreateDTO movieCreateDTO) {
        try {
            Optional<MovieOneDTO> movie = Optional.ofNullable(movieService.save(movieCreateDTO));

            if (movie.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", movie.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Movie not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    /**
     * @param id
     * @param movieUpdateDTO
     * @re }turn
     */
    @Override
    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody MovieUpdateDTO movieUpdateDTO) {
        try {
            Optional<MovieOneDTO> movie = Optional.ofNullable(movieService.update(id, movieUpdateDTO));
            if (movie.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", movie.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Movie not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    /**
     * @param id
     * @re }turn
     */
    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        try {
            Optional<MovieOneDTO> movie = Optional.ofNullable(movieService.delete(id));

            if (movie.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Movie num." + id + " has been deleted", null));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Movie not found", null));
            }
        } catch (Exception e) {
            logger.error(e.getMessage());
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }
}
        

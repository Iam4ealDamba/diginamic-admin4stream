package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.controller.interfaces.ControllerInterface;
import fr.iamdamba.admin4stream.dtos.movies.*;
import fr.iamdamba.admin4stream.dtos.movies.projection.MovieSearchProjection;
import fr.iamdamba.admin4stream.models.ResponseModel;
import fr.iamdamba.admin4stream.services.MovieService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController implements ControllerInterface<MovieCreateDTO, MovieUpdateDTO> {
    private final MovieService movieService;
    protected final Log logger = LogFactory.getLog(this.getClass());

    @PostMapping("/search")
    public ResponseEntity search(@RequestParam(required = false) String search, @PageableDefault Pageable pageable) {
        try {
            Page<MovieSearchProjection> result = movieService.search(search, pageable);
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", result));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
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
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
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
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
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
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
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
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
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
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }
}
        

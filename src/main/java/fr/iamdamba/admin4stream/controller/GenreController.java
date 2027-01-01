package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.controller.interfaces.ControllerInterface;
import fr.iamdamba.admin4stream.dtos.genres.GenreCreateDTO;
import fr.iamdamba.admin4stream.dtos.genres.GenreOneDTO;
import fr.iamdamba.admin4stream.dtos.genres.GenreSearchDto;
import fr.iamdamba.admin4stream.dtos.genres.GenreUpdateDTO;
import fr.iamdamba.admin4stream.entities.GenreEntity;
import fr.iamdamba.admin4stream.models.ResponseModel;
import fr.iamdamba.admin4stream.services.GenreService;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/genres")
public class GenreController implements ControllerInterface<GenreCreateDTO, GenreUpdateDTO> {
    @Autowired
    private GenreService genreService;

    /**
     * Retrieves all genres.
     *
     * @return A {@link ResponseEntity} containing a list of all genres if the request is successful,
     * or an error message if an exception occurs.
     */
    @Override
    @GetMapping
    public ResponseEntity all() {
        try {
            List<GenreOneDTO> genres = genreService.findAll();
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", genres));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * Retrieves a genre by its id.
     *
     * @param id The id of the genre to retrieve.
     * @return A {@link ResponseEntity} containing the genre if found,
     * or an error message if not found or if an exception occurs.
     */
    @Override
    @GetMapping("/{id}")
    public ResponseEntity one(@PathVariable Long id) {
        try {
            Optional<GenreOneDTO> genre = Optional.ofNullable(genreService.findById(id));

            if (genre.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", genre.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Genre not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * Creates a new genre with the given {@link GenreCreateDTO}.
     *
     * @param create The genre to create.
     * @return A {@link ResponseEntity} containing the newly created genre.
     */
    @Override
    @PostMapping()
    public ResponseEntity create(@RequestBody GenreCreateDTO create) {
        try {

            System.out.println(create.getName());
            Optional<GenreOneDTO> genre = Optional.ofNullable(genreService.save(create));

            if (genre.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", genre.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Genre not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * Retrieves a genre by its name.
     *
     * @param search The name of the genre to retrieve.
     * @return A {@link ResponseEntity} containing the genre if found,
     * or an error message if not found or if an exception occurs.
     */
    @PostMapping("/search")
    public ResponseEntity search(@RequestParam(required = false) String search, @PageableDefault(size = 10) Pageable page) {
        try {
            Page<GenreOneDTO> genres = genreService.search(search, page);
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", genres));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * Updates the genre with the given {@link GenreUpdateDTO} and {@code id}.
     *
     * @param id     The id of the genre to update.
     * @param update The genre to update.
     * @return A {@link ResponseEntity} containing the updated genre.
     */
    @Override
    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody GenreUpdateDTO update) {
        try {
            Optional<GenreOneDTO> genre = Optional.ofNullable(genreService.update(id, update));

            if (genre.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", genre.get()));
            } else {
                /**
                 * Deletes a genre with the given id.
                 *
                 * @param id The id of the genre to delete.
                 * @return A {@link ResponseEntity} containing the deleted genre.
                 */
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Genre not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * Deletes a genre with the given id.
     *
     * @param id The id of the genre to delete.
     * @return A {@link ResponseEntity} containing the deleted genre.
     */
    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        try {
            Optional<GenreOneDTO> genre = Optional.ofNullable(genreService.delete(id));

            if (genre.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Genre num." + id + " has been deleted", null));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Genre not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }
}

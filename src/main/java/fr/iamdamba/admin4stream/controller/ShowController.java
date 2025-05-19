package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.controller.interfaces.ControllerInterface;
import fr.iamdamba.admin4stream.dtos.shows.ShowCreateDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowOneDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowUpdateDTO;
import fr.iamdamba.admin4stream.models.ResponseModel;
import fr.iamdamba.admin4stream.services.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/show")
public class ShowController implements ControllerInterface<ShowCreateDTO, ShowUpdateDTO> {
    @Autowired
    private ShowService showService;


    /**
     * @return
     */
    @Override
    public ResponseEntity all() {
        try {
            List<ShowOneDTO> shows = showService.findAll();
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", shows));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    /**
     * @param id
     * @return
     */
    @Override
    public ResponseEntity one(Long id) {
        try {
            Optional<ShowOneDTO> show = Optional.ofNullable(showService.findById(id));

            if (show.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", show.get()));
            } else {
                return ResponseEntity.ok(new ResponseModel(400, "Show not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    /**
     * @param id
     * @param showCreateDTO
     * @return
     */
    @Override
    public ResponseEntity create(Long id, ShowCreateDTO showCreateDTO) {
        try {
            Optional<ShowOneDTO> show = Optional.ofNullable(showService.save(showCreateDTO));

            if (show.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", show.get()));
            } else {
                return ResponseEntity.ok(new ResponseModel(400, "Show not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    /**
     * @param id
     * @param showUpdateDTO
     * @return
     */
    @Override
    public ResponseEntity update(Long id, ShowUpdateDTO showUpdateDTO) {
        try {
            Optional<ShowOneDTO> show = Optional.ofNullable(showService.update(id, showUpdateDTO));

            if (show.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", show.get()));
            } else {
                return ResponseEntity.ok(new ResponseModel(400, "Show not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    /**
     * @param id
     * @return
     */
    @Override
    public ResponseEntity delete(Long id) {
        try {
            Optional<ShowOneDTO> show = Optional.ofNullable(showService.delete(id));

            if (show.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", show.get()));
            } else {
                return ResponseEntity.ok(new ResponseModel(400, "Show not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }
}

package fr.iamdamba.admin4stream.controller.interfaces;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Interface for all the controllers
 *
 * @param <Create>
 * @param <Update>
 */
public interface ControllerInterface<Create, Update> {

    public ResponseEntity all();

    public ResponseEntity one(Long id);

    public ResponseEntity create(Create create);

    public ResponseEntity update(Long id, Update update);


    public ResponseEntity delete(Long id);
}

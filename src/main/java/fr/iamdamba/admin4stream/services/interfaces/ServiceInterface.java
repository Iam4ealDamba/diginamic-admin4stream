package fr.iamdamba.admin4stream.services.interfaces;

import java.util.List;

public interface ServiceInterface<One, Create, Update, ID> {
    public One save(Create newEntity);

    public List<One> findAll();

    public One findById(ID id);

    public One update(ID id, Update newEntity);

    public One delete(ID id);
}

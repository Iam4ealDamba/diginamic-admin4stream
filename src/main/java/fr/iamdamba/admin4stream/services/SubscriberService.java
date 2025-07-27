package fr.iamdamba.admin4stream.services;

import com.meilisearch.sdk.model.SearchResult;
import fr.iamdamba.admin4stream.dtos.subscribers.*;
import fr.iamdamba.admin4stream.entities.SubscriberEntity;
import fr.iamdamba.admin4stream.enums.RoleEnum;
import fr.iamdamba.admin4stream.repositories.SubscriberRepository;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriberService implements ServiceInterface<SubscriberOneDto, SubscriberCreateDto, SubscriberUpdateDto, Long> {
    @Autowired
    private SubscriberRepository subscriberRepository;

    @Autowired
    private MeiliSearchService meiliSearchService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    protected final Log logger = LogFactory.getLog(this.getClass());

    public JSONObject search(SubscriberSearchDto searchDto) {
        SearchResult searchResult = null;
        try {
            searchResult = meiliSearchService.searchDocument("subscribers", searchDto.getQuery(), "", searchDto.getLimit(), searchDto.getOffset());
        } catch (Exception e) {
            logger.error("Error while searching in MeiliSearch: " + e.getMessage());
            return null;
        }
        if (searchResult == null) {
            return null;
        }

        JSONObject result = new JSONObject();
        result.put("hits", searchResult.getHits());
        result.put("query", searchDto.getQuery());
        result.put("timeTookInMs", searchResult.getProcessingTimeMs());
        result.put("limit", searchDto.getLimit());
        result.put("offset", searchDto.getOffset());
        result.put("total", searchResult.getEstimatedTotalHits());
        return result;
    }

    @Override
    public SubscriberOneDto save(SubscriberCreateDto newEntity) {
        if (subscriberRepository.existsByUsername(newEntity.getUsername())) {
            return null;
        } else {
            SubscriberEntity subscriberEntity = new SubscriberEntity();
            subscriberEntity.setUsername(newEntity.getUsername());
            subscriberEntity.setEmail(newEntity.getEmail());
            subscriberEntity.setFirstName(newEntity.getFirstName());
            subscriberEntity.setLastName(newEntity.getLastName());
            subscriberEntity.setAvatar(newEntity.getAvatar());
            subscriberEntity.setPassword(passwordEncoder.encode(newEntity.getPassword()));
            subscriberEntity.setRole(RoleEnum.SUBSCRIBER);

            SubscriberEntity subscriberEntitySaved = subscriberRepository.save(subscriberEntity);
            SubscriberOneDto subscriberOneDto = SubscriberOneDto.build(subscriberEntitySaved);

            try {
                meiliSearchService.addDocument("subscribers", subscriberOneDto.toString());
            } catch (Exception e) {
                logger.error("Error while adding document to MeiliSearch: " + e.getMessage());
            }

            return SubscriberOneDto.build(subscriberEntity);
        }
    }

    @Override
    public List<SubscriberOneDto> findAll() {
        return subscriberRepository.findAll().stream().map(SubscriberOneDto::build).toList();
    }

    @Override
    public SubscriberOneDto findById(Long aLong) {
        if (subscriberRepository.findById(aLong).isEmpty()) {
            return null;
        } else {
            return SubscriberOneDto.build(subscriberRepository.findById(aLong).get());
        }
    }

    @Override
    public SubscriberOneDto update(Long aLong, SubscriberUpdateDto newEntity) {
        if (subscriberRepository.findById(aLong).isEmpty()) {
            return null;
        } else {
            SubscriberEntity subscriberEntity = subscriberRepository.findById(aLong).get();
            subscriberEntity.setUsername(newEntity.getUsername());
            subscriberEntity.setEmail(newEntity.getEmail());
            subscriberEntity.setFirstName(newEntity.getFirstName());
            subscriberEntity.setLastName(newEntity.getLastName());
            subscriberEntity.setAvatar(newEntity.getAvatar());

            SubscriberEntity subscriberEntitySaved = subscriberRepository.save(subscriberEntity);
            SubscriberOneDto subscriberOneDto = SubscriberOneDto.build(subscriberEntitySaved);

            try {
                meiliSearchService.updateDocument("subscribers", subscriberOneDto.toString());
            } catch (Exception e) {
                logger.error("Error while updating document to MeiliSearch: " + e.getMessage());
            }

            return SubscriberOneDto.build(subscriberEntity);
        }
    }

    public SubscriberOneDto updatePassword(Long id, SubscriberPasswordUpdateDTO passwordDTO) {
        if (subscriberRepository.findById(id).isEmpty()) {
            return null;
        } else {
            SubscriberEntity subscriberEntity = subscriberRepository.findById(id).get();
            if (!passwordEncoder.matches(passwordDTO.getOldPassword(), subscriberEntity.getPassword())) {
                return null;
            }
            subscriberEntity.setPassword(passwordEncoder.encode(passwordDTO.getPassword()));
            SubscriberEntity subscriberEntitySaved = subscriberRepository.save(subscriberEntity);

            return SubscriberOneDto.build(subscriberEntitySaved);
        }
    }

    @Override
    public SubscriberOneDto delete(Long id) {
        if (subscriberRepository.findById(id).isEmpty()) {
            return null;
        } else {
            SubscriberEntity subscriberEntity = subscriberRepository.findById(id).get();
            subscriberRepository.delete(subscriberEntity);

            try {
                meiliSearchService.deleteDocument("subscribers", id.toString());
            } catch (Exception e) {
                logger.error("Error while deleting document to MeiliSearch: " + e.getMessage());
            }

            return SubscriberOneDto.build(subscriberEntity);
        }
    }
}

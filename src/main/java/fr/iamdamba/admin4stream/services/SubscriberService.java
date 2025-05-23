package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.dtos.subscribers.SubscriberCreateDto;
import fr.iamdamba.admin4stream.dtos.subscribers.SubscriberOneDto;
import fr.iamdamba.admin4stream.dtos.subscribers.SubscriberUpdateDto;
import fr.iamdamba.admin4stream.entities.SubscriberEntity;
import fr.iamdamba.admin4stream.enums.RoleEnum;
import fr.iamdamba.admin4stream.repositories.SubscriberRepository;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriberService implements ServiceInterface<SubscriberOneDto, SubscriberCreateDto, SubscriberUpdateDto, Long> {
    @Autowired
    private SubscriberRepository subscriberRepository;

    @Override
    public SubscriberOneDto save(SubscriberCreateDto newEntity) {
        if (subscriberRepository.existsByUsername(newEntity.getUsername())) {
            return null;
        } else {
            SubscriberEntity subscriberEntity = new SubscriberEntity();
            subscriberEntity.setUsername(newEntity.getUsername());
            subscriberEntity.setEmail(newEntity.getEmail());
            subscriberEntity.setPassword(newEntity.getPassword());
            subscriberEntity.setRole(RoleEnum.SUBSCRIBER);
            subscriberRepository.save(subscriberEntity);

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
            subscriberEntity.setPassword(newEntity.getPassword());
            subscriberRepository.save(subscriberEntity);

            return SubscriberOneDto.build(subscriberEntity);
        }
    }

    @Override
    public SubscriberOneDto delete(Long aLong) {
        if (subscriberRepository.findById(aLong).isEmpty()) {
            return null;
        } else {
            SubscriberEntity subscriberEntity = subscriberRepository.findById(aLong).get();
            subscriberRepository.delete(subscriberEntity);

            return SubscriberOneDto.build(subscriberEntity);
        }
    }
}

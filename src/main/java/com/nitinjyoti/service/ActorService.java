package com.nitinjyoti.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nitinjyoti.actor.entity.ActorEntity;
import com.nitinjyoti.actor.entity.exception.ActorException;
import com.nitinjyoti.actor.entity.repository.ActorRepository;


@Service
@Transactional(readOnly=true)
public class ActorService {

    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository){
        this.actorRepository = actorRepository;
    }

    public List<ActorEntity> fetchAllActors(){
        return actorRepository.findAll();
    }

    public ActorEntity findActorById(Long id){
        return actorRepository.findById(id).orElseThrow(()-> new ActorException("actor id not found"+id));
    }

    public ActorEntity findActorByName(String name){
        return actorRepository.findByFirstName(name).orElseThrow(()-> new ActorException("actor name not found"+name));
    }
}

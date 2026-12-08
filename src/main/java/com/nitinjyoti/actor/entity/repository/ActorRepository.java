package com.nitinjyoti.actor.entity.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nitinjyoti.actor.entity.ActorEntity;

@Repository
public interface ActorRepository extends JpaRepository<ActorEntity,Long> {

    Optional<ActorEntity> findByFirstName(String firstName);

//    List<ActorEntity> listAllActors();
    
}

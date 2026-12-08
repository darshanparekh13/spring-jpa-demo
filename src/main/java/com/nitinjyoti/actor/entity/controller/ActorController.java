package com.nitinjyoti.actor.entity.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nitinjyoti.actor.entity.ActorEntity;
import com.nitinjyoti.service.ActorService;

@RestController
@RequestMapping("/api/actor")
public class ActorController {

    private ActorService actorService;

    public ActorController(ActorService actorService){
        this.actorService = actorService;
    }

    @GetMapping
    public ResponseEntity <List<ActorEntity>> fetchAllActors(){
           return ResponseEntity.status(HttpStatus.OK).body(actorService.fetchAllActors());
    }

    @GetMapping("/{name}")
    public ResponseEntity<ActorEntity> getActorDetail(@PathVariable String name){
        return ResponseEntity.status(HttpStatus.OK).body(actorService.findActorByName(name));
    }
}

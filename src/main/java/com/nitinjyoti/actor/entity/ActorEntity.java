package com.nitinjyoti.actor.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name="actor")
public class ActorEntity {

    @Id
    @Column(name="actor_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="first_name")
    private String firstName;

    @Column(name="last_name")
    private String lastnName;

    @Column(name="last_update")
    private LocalDateTime lastUpdate;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastnName() {
        return lastnName;
    }

    public void setLastnName(String lastnName) {
        this.lastnName = lastnName;
    }

    public LocalDateTime getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}

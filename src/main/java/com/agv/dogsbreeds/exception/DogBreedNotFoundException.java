package com.agv.dogsbreeds.exception;

import lombok.Getter;

@Getter
public class DogBreedNotFoundException extends RuntimeException {

    private final Long id;

    public DogBreedNotFoundException(Long id) {
        super("Dog breed not found with id: " + id);
        this.id = id;
    }

    public DogBreedNotFoundException(String name) {
        super("Dog breed not found with name: " + name);
        this.id = null;
    }
}

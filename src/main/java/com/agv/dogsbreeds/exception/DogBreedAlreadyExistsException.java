package com.agv.dogsbreeds.exception;

public class DogBreedAlreadyExistsException extends RuntimeException {

    public DogBreedAlreadyExistsException(String name) {
        super("Dog breed already exists with name: " + name);
    }
}

package com.agv.dogsbreeds.mapper;

import com.agv.dogsbreeds.dto.DogBreedDto;
import com.agv.dogsbreeds.entity.DogBreed;
import org.springframework.stereotype.Component;

@Component
public class DogBreedMapper {

    public DogBreed toEntity(DogBreedDto.Request request) {
        return DogBreed.builder()
                .name(request.getName())
                .origin(request.getOrigin())
                .description(request.getDescription())
                .sizeCategory(request.getSizeCategory())
                .lifeExpectancyMin(request.getLifeExpectancyMin())
                .lifeExpectancyMax(request.getLifeExpectancyMax())
                .averageWeightKg(request.getAverageWeightKg())
                .temperament(request.getTemperament())
                .hypoallergenic(request.getHypoallergenic())
                .build();
    }

    public DogBreedDto.Response toResponse(DogBreed entity) {
        return DogBreedDto.Response.builder()
                .id(entity.getId())
                .name(entity.getName())
                .origin(entity.getOrigin())
                .description(entity.getDescription())
                .sizeCategory(entity.getSizeCategory())
                .lifeExpectancyMin(entity.getLifeExpectancyMin())
                .lifeExpectancyMax(entity.getLifeExpectancyMax())
                .averageWeightKg(entity.getAverageWeightKg())
                .temperament(entity.getTemperament())
                .hypoallergenic(entity.getHypoallergenic())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public void updateEntity(DogBreed entity, DogBreedDto.Request request) {
        entity.setName(request.getName());
        entity.setOrigin(request.getOrigin());
        entity.setDescription(request.getDescription());
        entity.setSizeCategory(request.getSizeCategory());
        entity.setLifeExpectancyMin(request.getLifeExpectancyMin());
        entity.setLifeExpectancyMax(request.getLifeExpectancyMax());
        entity.setAverageWeightKg(request.getAverageWeightKg());
        entity.setTemperament(request.getTemperament());
        entity.setHypoallergenic(request.getHypoallergenic());
    }
}

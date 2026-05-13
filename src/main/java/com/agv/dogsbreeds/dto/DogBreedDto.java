package com.agv.dogsbreeds.dto;

import com.agv.dogsbreeds.entity.DogBreed;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

public class DogBreedDto {

    // ---- Request DTO ----

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {

        @NotBlank(message = "Name is required")
        @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
        private String name;

        @NotBlank(message = "Origin is required")
        @Size(max = 100, message = "Origin must be at most 100 characters")
        private String origin;

        @Size(max = 500, message = "Description must be at most 500 characters")
        private String description;

        private DogBreed.SizeCategory sizeCategory;

        @Positive(message = "Life expectancy min must be positive")
        private Integer lifeExpectancyMin;

        @Positive(message = "Life expectancy max must be positive")
        private Integer lifeExpectancyMax;

        @Positive(message = "Average weight must be positive")
        private Double averageWeightKg;

        @Size(max = 200, message = "Temperament must be at most 200 characters")
        private String temperament;

        private Boolean hypoallergenic;
    }

    // ---- Response DTO ----

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Response {

        private Long id;
        private String name;
        private String origin;
        private String description;
        private DogBreed.SizeCategory sizeCategory;
        private Integer lifeExpectancyMin;
        private Integer lifeExpectancyMax;
        private Double averageWeightKg;
        private String temperament;
        private Boolean hypoallergenic;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }
}

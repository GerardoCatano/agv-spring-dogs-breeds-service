package com.agv.dogsbreeds.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "dog_breeds")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DogBreed {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    @Column(nullable = false, unique = true)
    private String name;

    @NotBlank(message = "Origin is required")
    @Size(max = 100, message = "Origin must be at most 100 characters")
    @Column(nullable = false)
    private String origin;

    @Size(max = 500, message = "Description must be at most 500 characters")
    @Column(length = 500)
    private String description;

    @Column(name = "size_category")
    @Enumerated(EnumType.STRING)
    private SizeCategory sizeCategory;

    @Column(name = "life_expectancy_min")
    private Integer lifeExpectancyMin;

    @Column(name = "life_expectancy_max")
    private Integer lifeExpectancyMax;

    @Column(name = "average_weight_kg")
    private Double averageWeightKg;

    @Column(name = "temperament")
    @Size(max = 200, message = "Temperament must be at most 200 characters")
    private String temperament;

    @Column(name = "hypoallergenic")
    private Boolean hypoallergenic;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum SizeCategory {
        SMALL, MEDIUM, LARGE, GIANT
    }
}

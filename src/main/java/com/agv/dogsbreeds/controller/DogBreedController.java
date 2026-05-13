package com.agv.dogsbreeds.controller;

import com.agv.dogsbreeds.dto.DogBreedDto;
import com.agv.dogsbreeds.entity.DogBreed;
import com.agv.dogsbreeds.service.DogBreedService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/breeds")
@RequiredArgsConstructor
@Tag(name = "Dog Breeds", description = "CRUD operations for dog breeds")
public class DogBreedController {

    private final DogBreedService service;

    // ---- CREATE ----

    @PostMapping
    @Operation(summary = "Create a new dog breed")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Breed created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid request body"),
        @ApiResponse(responseCode = "409", description = "Breed already exists")
    })
    public ResponseEntity<DogBreedDto.Response> create(
            @Valid @RequestBody DogBreedDto.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    // ---- READ ALL ----

    @GetMapping
    @Operation(summary = "Get all dog breeds")
    @ApiResponse(responseCode = "200", description = "List of all breeds")
    public ResponseEntity<List<DogBreedDto.Response>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // ---- READ BY ID ----

    @GetMapping("/{id}")
    @Operation(summary = "Get a dog breed by ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Breed found"),
        @ApiResponse(responseCode = "404", description = "Breed not found")
    })
    public ResponseEntity<DogBreedDto.Response> findById(
            @Parameter(description = "Dog breed ID") @PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    // ---- FILTER: by size ----

    @GetMapping("/size/{sizeCategory}")
    @Operation(summary = "Get breeds by size category")
    public ResponseEntity<List<DogBreedDto.Response>> findBySize(
            @Parameter(description = "Size category: SMALL, MEDIUM, LARGE, GIANT")
            @PathVariable DogBreed.SizeCategory sizeCategory) {
        return ResponseEntity.ok(service.findBySize(sizeCategory));
    }

    // ---- FILTER: by origin ----

    @GetMapping("/origin/{origin}")
    @Operation(summary = "Get breeds by country of origin")
    public ResponseEntity<List<DogBreedDto.Response>> findByOrigin(
            @Parameter(description = "Country of origin") @PathVariable String origin) {
        return ResponseEntity.ok(service.findByOrigin(origin));
    }

    // ---- FILTER: hypoallergenic ----

    @GetMapping("/hypoallergenic")
    @Operation(summary = "Get breeds by hypoallergenic property")
    public ResponseEntity<List<DogBreedDto.Response>> findByHypoallergenic(
            @Parameter(description = "true or false") @RequestParam Boolean value) {
        return ResponseEntity.ok(service.findByHypoallergenic(value));
    }

    // ---- SEARCH ----

    @GetMapping("/search")
    @Operation(summary = "Search breeds by keyword in name, description, or temperament")
    public ResponseEntity<List<DogBreedDto.Response>> search(
            @Parameter(description = "Search keyword") @RequestParam String keyword) {
        return ResponseEntity.ok(service.search(keyword));
    }

    // ---- UPDATE ----

    @PutMapping("/{id}")
    @Operation(summary = "Update a dog breed")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Breed updated successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid request body"),
        @ApiResponse(responseCode = "404", description = "Breed not found"),
        @ApiResponse(responseCode = "409", description = "Breed name already taken")
    })
    public ResponseEntity<DogBreedDto.Response> update(
            @Parameter(description = "Dog breed ID") @PathVariable Long id,
            @Valid @RequestBody DogBreedDto.Request request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    // ---- DELETE ----

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a dog breed")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Breed deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Breed not found")
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "Dog breed ID") @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

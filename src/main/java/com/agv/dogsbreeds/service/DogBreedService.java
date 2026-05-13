package com.agv.dogsbreeds.service;

import com.agv.dogsbreeds.dto.DogBreedDto;
import com.agv.dogsbreeds.entity.DogBreed;
import com.agv.dogsbreeds.exception.DogBreedAlreadyExistsException;
import com.agv.dogsbreeds.exception.DogBreedNotFoundException;
import com.agv.dogsbreeds.mapper.DogBreedMapper;
import com.agv.dogsbreeds.repository.DogBreedRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class DogBreedService {

    private final DogBreedRepository repository;
    private final DogBreedMapper mapper;

    // ---- CREATE ----

    public DogBreedDto.Response create(DogBreedDto.Request request) {
        log.debug("Creating dog breed: {}", request.getName());

        if (repository.existsByNameIgnoreCase(request.getName())) {
            throw new DogBreedAlreadyExistsException(request.getName());
        }

        DogBreed entity = mapper.toEntity(request);
        DogBreed saved = repository.save(entity);

        log.info("Dog breed created with id: {}", saved.getId());
        return mapper.toResponse(saved);
    }

    // ---- READ ----

    @Transactional(readOnly = true)
    public List<DogBreedDto.Response> findAll() {
        log.debug("Fetching all dog breeds");
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public DogBreedDto.Response findById(Long id) {
        log.debug("Fetching dog breed with id: {}", id);
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new DogBreedNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public List<DogBreedDto.Response> findBySize(DogBreed.SizeCategory sizeCategory) {
        log.debug("Fetching dog breeds by size: {}", sizeCategory);
        return repository.findBySizeCategory(sizeCategory)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<DogBreedDto.Response> findByOrigin(String origin) {
        log.debug("Fetching dog breeds by origin: {}", origin);
        return repository.findByOriginIgnoreCase(origin)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<DogBreedDto.Response> findByHypoallergenic(Boolean hypoallergenic) {
        log.debug("Fetching dog breeds by hypoallergenic: {}", hypoallergenic);
        return repository.findByHypoallergenic(hypoallergenic)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<DogBreedDto.Response> search(String keyword) {
        log.debug("Searching dog breeds with keyword: {}", keyword);
        return repository.searchByKeyword(keyword)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    // ---- UPDATE ----

    public DogBreedDto.Response update(Long id, DogBreedDto.Request request) {
        log.debug("Updating dog breed with id: {}", id);

        DogBreed entity = repository.findById(id)
                .orElseThrow(() -> new DogBreedNotFoundException(id));

        // Check name conflict only if the name is actually changing
        if (!entity.getName().equalsIgnoreCase(request.getName())
                && repository.existsByNameIgnoreCase(request.getName())) {
            throw new DogBreedAlreadyExistsException(request.getName());
        }

        mapper.updateEntity(entity, request);
        DogBreed updated = repository.save(entity);

        log.info("Dog breed updated with id: {}", updated.getId());
        return mapper.toResponse(updated);
    }

    // ---- DELETE ----

    public void delete(Long id) {
        log.debug("Deleting dog breed with id: {}", id);

        if (!repository.existsById(id)) {
            throw new DogBreedNotFoundException(id);
        }

        repository.deleteById(id);
        log.info("Dog breed deleted with id: {}", id);
    }
}

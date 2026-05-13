package com.agv.dogsbreeds.repository;

import com.agv.dogsbreeds.entity.DogBreed;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DogBreedRepository extends JpaRepository<DogBreed, Long> {

    Optional<DogBreed> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);

    List<DogBreed> findBySizeCategory(DogBreed.SizeCategory sizeCategory);

    List<DogBreed> findByOriginIgnoreCase(String origin);

    List<DogBreed> findByHypoallergenic(Boolean hypoallergenic);

    @Query("SELECT d FROM DogBreed d WHERE LOWER(d.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(d.description) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(d.temperament) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<DogBreed> searchByKeyword(@Param("keyword") String keyword);
}

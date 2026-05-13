package com.agv.dogsbreeds;

import com.agv.dogsbreeds.dto.DogBreedDto;
import com.agv.dogsbreeds.entity.DogBreed;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class DogBreedControllerIntegrationTest {

    private static final String BASE_URL = "/api/v1/breeds";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private DogBreedDto.Request buildRequest(String name) {
        return DogBreedDto.Request.builder()
                .name(name)
                .origin("Test Country")
                .description("A test breed")
                .sizeCategory(DogBreed.SizeCategory.MEDIUM)
                .lifeExpectancyMin(10)
                .lifeExpectancyMax(14)
                .averageWeightKg(15.0)
                .temperament("Friendly, Calm")
                .hypoallergenic(false)
                .build();
    }

    @Test
    @DisplayName("POST /api/v1/breeds - should create a new breed")
    void shouldCreateBreed() throws Exception {
        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(buildRequest("TestDog"))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("TestDog"))
                .andExpect(jsonPath("$.id").isNumber());
    }

    @Test
    @DisplayName("GET /api/v1/breeds - should return all breeds")
    void shouldReturnAllBreeds() throws Exception {
        mockMvc.perform(get(BASE_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", not(empty())));
    }

    @Test
    @DisplayName("GET /api/v1/breeds/{id} - should return breed by ID")
    void shouldReturnBreedById() throws Exception {
        mockMvc.perform(get(BASE_URL + "/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    @DisplayName("GET /api/v1/breeds/{id} - should return 404 when not found")
    void shouldReturn404WhenBreedNotFound() throws Exception {
        mockMvc.perform(get(BASE_URL + "/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").exists());
    }

    @Test
    @DisplayName("PUT /api/v1/breeds/{id} - should update an existing breed")
    void shouldUpdateBreed() throws Exception {
        DogBreedDto.Request updated = buildRequest("UpdatedBreed");

        mockMvc.perform(put(BASE_URL + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("UpdatedBreed"));
    }

    @Test
    @DisplayName("DELETE /api/v1/breeds/{id} - should delete a breed")
    void shouldDeleteBreed() throws Exception {
        mockMvc.perform(delete(BASE_URL + "/1"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get(BASE_URL + "/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("POST /api/v1/breeds - should return 409 when breed name already exists")
    void shouldReturn409OnDuplicateName() throws Exception {
        // First creation
        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(buildRequest("DuplicateDog"))))
                .andExpect(status().isCreated());

        // Duplicate
        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(buildRequest("DuplicateDog"))))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("POST /api/v1/breeds - should return 400 when name is blank")
    void shouldReturn400WhenNameIsBlank() throws Exception {
        DogBreedDto.Request invalid = buildRequest("");

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.name").exists());
    }

    @Test
    @DisplayName("GET /api/v1/breeds/size/SMALL - should return small breeds")
    void shouldReturnBreedsBySize() throws Exception {
        mockMvc.perform(get(BASE_URL + "/size/SMALL"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].sizeCategory", everyItem(is("SMALL"))));
    }

    @Test
    @DisplayName("GET /api/v1/breeds/search?keyword=friendly - should return matching breeds")
    void shouldSearchBreedsByKeyword() throws Exception {
        mockMvc.perform(get(BASE_URL + "/search").param("keyword", "friendly"))
                .andExpect(status().isOk());
    }
}

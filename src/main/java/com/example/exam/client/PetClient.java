package com.example.exam.client;

import com.example.exam.model.Pet;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PetClient {

    @Value("https://petstore.swagger.io/v2/pet")
    private String CLIENT_PLANETS;

    private final RestTemplate restTemplate;

    public PetClient(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

    public Pet getPetById(Long id) {
        String url = CLIENT_PLANETS + "/"+ id;
        return restTemplate.getForObject(url, Pet.class);
    }

    public Pet createPet(Pet pet) {
        return restTemplate.postForObject(CLIENT_PLANETS, pet, Pet.class);
    }
}

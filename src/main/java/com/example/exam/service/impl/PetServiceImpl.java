package com.example.exam.service.impl;

import com.example.exam.client.PetClient;
import com.example.exam.model.Pet;
import com.example.exam.response.PetResponse;
import com.example.exam.service.PetService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.sql.Timestamp;
import java.util.UUID;

@Slf4j
@Service
public class PetServiceImpl implements PetService {

    @Autowired
    private PetClient petClient;

    @Override
    public Pet getPetById(Long id) {
        Pet pet = petClient.getPetById(id);
        log.info(String.valueOf(pet));
        return pet;
    }

    @Override
    public PetResponse createPet(Pet pet) {
        Pet createPet = petClient.createPet(pet);
        return converToResponse(createPet);
    }

    public PetResponse converToResponse(Pet pet) {
        PetResponse petResponse = new PetResponse();
        Timestamp currentTimeStamp = new Timestamp(System.currentTimeMillis());
        petResponse.setDateCreate(currentTimeStamp.toLocalDateTime());
        petResponse.setName(pet.getName());
        petResponse.setStatus(pet.getStatus());
        petResponse.setTransactionId(UUID.randomUUID());
        log.info(String.valueOf(petResponse));
        return petResponse;
    }
}

package com.example.exam.service;

import com.example.exam.model.Pet;
import com.example.exam.response.PetResponse;

public interface PetService {
    Pet getPetById(Long id);
    PetResponse createPet(Pet pet);
}

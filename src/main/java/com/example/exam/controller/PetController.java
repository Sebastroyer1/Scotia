package com.example.exam.controller;
import com.example.exam.model.Pet;
import com.example.exam.response.PetResponse;
import com.example.exam.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pets")
public class PetController {

    @Autowired
    private PetService petService;

    @GetMapping("/{id}")
    public Pet getPet(@PathVariable Long id) {
        Pet pet = petService.getPetById(id);
        return pet;
    }

    @PostMapping
    public PetResponse createPet(@RequestBody Pet pet) {
        PetResponse createdPet = petService.createPet(pet);
        return createdPet;
    }

}

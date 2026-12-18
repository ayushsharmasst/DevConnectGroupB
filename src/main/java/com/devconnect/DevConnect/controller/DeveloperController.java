package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.PageResponseDTO;
import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.service.DeveloperService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {

    /*
    Constructor Injection
     */
    private final DeveloperService developerService;

    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }


    @GetMapping
    public ResponseEntity<PageResponseDTO<DeveloperResponseDTO>> getAllDevelopers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "name") String sort,
            @RequestParam(defaultValue = "asc") String order
    ) {
        PageResponseDTO<DeveloperResponseDTO> pageResponse = developerService.getAllDevelopers(
                page, size, sort, order);

        return ResponseEntity.ok(pageResponse);
    }

    // Path Variable
    @GetMapping("/{id}")
    public ResponseEntity<DeveloperResponseDTO> getDeveloperByID(@PathVariable Long id) {
        DeveloperResponseDTO responseDTO = developerService.getDeveloperByID(id);

        return ResponseEntity.ok(responseDTO);

    }

    @GetMapping("/search")
    public ResponseEntity<PageResponseDTO<DeveloperResponseDTO>> getDevelopersBySkill(
            @RequestParam String skill,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "name") String sort,
            @RequestParam(defaultValue = "asc") String order
    ) {

        PageResponseDTO<DeveloperResponseDTO> developerWithSkills = developerService.getDevelopersBySkill(
                skill, page, size, sort, order);

        if(developerWithSkills == null || developerWithSkills.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(developerWithSkills);
    }

    @PostMapping
    public ResponseEntity<DeveloperResponseDTO> addDeveloper(@Valid @RequestBody CreateDeveloperRequestDTO request) {

        DeveloperResponseDTO responseDTO = developerService.addDeveloper(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);

    }

//    @PostMapping()
//    public ResponseEntity<Developer> createDeveloper(@RequestBody Developer developer) {
//        developer.setId(idCounter.getAndIncrement());
//        developers.put(developer.getId(), developer);
//        return ResponseEntity.status(HttpStatus.CREATED).build();
//    }


    @PutMapping("/{id}")
    public ResponseEntity<Developer> replaceDeveloper(@PathVariable Long id, @RequestBody Developer developer) {

        Developer newDeveloper = developerService.replaceDeveloper(id, developer);

        if(newDeveloper == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(newDeveloper);

    }

    @PatchMapping("/{id}")
    public ResponseEntity<Developer> updateDeveloper(@PathVariable Long developerId,
                                                     Map<String, Object> updatedValues) {
        return ResponseEntity.ok(developerService.updateDeveloper(developerId, updatedValues));
    }


}

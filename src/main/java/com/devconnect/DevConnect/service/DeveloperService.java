package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.PageResponseDTO;
import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.model.Developer;

import java.util.List;
import java.util.Map;

public interface DeveloperService {

    /*
    Returns all the developers present in the Developer Store
     */
    public PageResponseDTO<DeveloperResponseDTO> getAllDevelopers(
            int page,
            int size,
            String sort,
            String order
    );

    public DeveloperResponseDTO getDeveloperByID(Long developerId);

    public List<Developer> getDevelopersBySkill(
            String skill,
            int page,
            int size,
            String sort,
            String order);

    public DeveloperResponseDTO addDeveloper(CreateDeveloperRequestDTO requestDTO);

    public Developer replaceDeveloper(Long developerId, Developer newDeveloper);

    public Developer updateDeveloper(Long developerId, Map<String, Object> updatedValues);

}

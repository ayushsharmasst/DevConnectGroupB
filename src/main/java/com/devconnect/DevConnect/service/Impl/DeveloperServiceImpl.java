package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.PageResponseDTO;
import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.exception.DuplicateResourceException;
import com.devconnect.DevConnect.exception.ResourceNotFoundException;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    private static final int MAX_SIZE = 100;
    private static final int DEFAULT_SIZE = 20;
    private static final int DEFAULT_PAGE = 0;

    DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }


    @Override
    @Transactional
    public PageResponseDTO<DeveloperResponseDTO> getAllDevelopers(
            int page,
            int size,
            String sort,
            String order
    ) {
        if(size > MAX_SIZE) {
            size = MAX_SIZE;
        }
        if(size <1) {
            size = DEFAULT_SIZE;
        }

        Sort sorted;

        if(order.equals("asc")){
            sorted = Sort.by(Sort.Direction.ASC, "name");
        } else {
            sorted = Sort.by(Sort.Direction.DESC, "name");
        }

        Pageable pageable = PageRequest.of(page, size, sorted);

        Page<Developer> developerPage = developerRepository.findAll(pageable);

        Page<DeveloperResponseDTO> responsePage = developerPage.map(
                DeveloperResponseDTO::from);

        PageResponseDTO<DeveloperResponseDTO> responseDTO =
                PageResponseDTO.of(responsePage);

        return responseDTO;
    }

    @Override
    @Transactional
    public DeveloperResponseDTO getDeveloperByID(Long developerId) {
//        try {
//            Developer developer = developerRepository.getReferenceById(developerId);
//
//            System.out.println(developer.getSkills().size());
//
//            return DeveloperResponseDTO.from(developer);
//        } catch (EntityNotFoundException e) {
//            throw new ResourceNotFoundException(
//                    "Developer",
//                    "DeveloperId",
//                    developerId
//            );
//        }

        Optional<Developer> developer = developerRepository.findById(developerId);

        if(developer.isPresent()) {
            return DeveloperResponseDTO.from(developer.get());
        }

        throw new ResourceNotFoundException("Developer", "developerId", developerId);
    }

    @Override
    public List<Developer> getDevelopersBySkill(
            String skill,
            int page,
            int size,
            String sort,
            String order) {
        if(size > MAX_SIZE) {
            size = MAX_SIZE;
        }
        if(size <1) {
            size = DEFAULT_SIZE;
        }

        Sort sorted;

        if(order.equals("asc")){
            sorted = Sort.by(Sort.Direction.ASC, "name");
        } else {
            sorted = Sort.by(Sort.Direction.DESC, "name");
        }

        Pageable pageable = PageRequest.of(page, size, sorted);

        Page<Developer> developerPage = developerRepository.findDevelopersBySkill(
                skill, pageable);
    }

    @Override
    public DeveloperResponseDTO addDeveloper(CreateDeveloperRequestDTO requestDTO) {
        //Duplicate Check
        if(developerRepository.existsByEmail(requestDTO.getEmail())) {
            throw new DuplicateResourceException(
                    "Developer",
                    "Email",
                    requestDTO.getEmail());
        }
        if(developerRepository.existsByPhoneNumber(requestDTO.getPhoneNumber())) {
            throw new DuplicateResourceException(
                    "Developer",
                    "Phone Number",
                    requestDTO.getPhoneNumber());
        }

        Developer newDeveloper = new Developer();
        newDeveloper.setName(requestDTO.getName());
        newDeveloper.setEmail(requestDTO.getEmail());
        newDeveloper.setPhoneNumber(requestDTO.getPhoneNumber());
        newDeveloper.setBio(requestDTO.getBio());
        newDeveloper.setYearsOfExperience(requestDTO.getYearsOfExperience());


        Developer savedDeveloper = developerRepository.save(newDeveloper);

        return DeveloperResponseDTO.from(savedDeveloper);

    }

    @Override
    public Developer replaceDeveloper(Long developerId, Developer newDeveloper) {
        return null;
    }

    @Override
    public Developer updateDeveloper(Long developerId, Map<String, Object> updatedValues) {
        return null;
    }
}

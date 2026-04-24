package com.example.school.service;

import com.example.school.dto.SchoolClassDto;
import com.example.school.exception.ResourceNotFoundException;
import com.example.school.repository.SchoolClassRepository;
import com.example.school.util.DtoMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SchoolClassService {

    private final SchoolClassRepository schoolClassRepository;
    private final DtoMapper dtoMapper;

    public SchoolClassService(SchoolClassRepository schoolClassRepository, DtoMapper dtoMapper) {
        this.schoolClassRepository = schoolClassRepository;
        this.dtoMapper = dtoMapper;
    }

    public Page<SchoolClassDto> getAllClasses(Pageable pageable) {
        return schoolClassRepository.findAll(pageable).map(dtoMapper::toSchoolClassDto);
    }

    public void validateClassExists(Long classId) {
        if (!schoolClassRepository.existsById(classId)) {
            throw new ResourceNotFoundException("School class with id " + classId + " not found");
        }
    }
}

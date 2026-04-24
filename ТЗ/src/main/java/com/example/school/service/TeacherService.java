package com.example.school.service;

import com.example.school.dto.TeacherDto;
import com.example.school.repository.TeacherRepository;
import com.example.school.util.DtoMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final DtoMapper dtoMapper;

    public TeacherService(TeacherRepository teacherRepository, DtoMapper dtoMapper) {
        this.teacherRepository = teacherRepository;
        this.dtoMapper = dtoMapper;
    }

    public Page<TeacherDto> getAllTeachers(Pageable pageable) {
        return teacherRepository.findAll(pageable).map(dtoMapper::toTeacherDto);
    }
}

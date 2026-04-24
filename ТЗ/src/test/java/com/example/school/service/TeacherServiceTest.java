package com.example.school.service;

import com.example.school.dto.TeacherDto;
import com.example.school.entity.Teacher;
import com.example.school.repository.TeacherRepository;
import com.example.school.util.DtoMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TeacherServiceTest {

    @Mock
    private TeacherRepository teacherRepository;

    @Mock
    private DtoMapper dtoMapper;

    @InjectMocks
    private TeacherService teacherService;

    @Test
    void shouldReturnTeachersPage() {
        Teacher teacher = new Teacher();
        teacher.setId(1L);
        teacher.setName("Teacher");
        teacher.setSubject("Math");

        TeacherDto dto = new TeacherDto(1L, "Teacher", "Math");
        PageRequest pageable = PageRequest.of(0, 10);

        when(teacherRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(teacher)));
        when(dtoMapper.toTeacherDto(teacher)).thenReturn(dto);

        Page<TeacherDto> result = teacherService.getAllTeachers(pageable);

        assertEquals(1, result.getTotalElements());
        assertEquals("Teacher", result.getContent().get(0).getName());
    }
}

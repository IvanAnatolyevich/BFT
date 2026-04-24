package com.example.school.service;

import com.example.school.dto.SchoolClassDto;
import com.example.school.entity.SchoolClass;
import com.example.school.exception.ResourceNotFoundException;
import com.example.school.repository.SchoolClassRepository;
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
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SchoolClassServiceTest {

    @Mock
    private SchoolClassRepository schoolClassRepository;

    @Mock
    private DtoMapper dtoMapper;

    @InjectMocks
    private SchoolClassService schoolClassService;

    @Test
    void shouldReturnClassesPage() {
        SchoolClass schoolClass = new SchoolClass();
        schoolClass.setId(1L);
        schoolClass.setClassName("9A");

        SchoolClassDto dto = new SchoolClassDto(1L, "9A");
        PageRequest pageable = PageRequest.of(0, 10);

        when(schoolClassRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(schoolClass)));
        when(dtoMapper.toSchoolClassDto(schoolClass)).thenReturn(dto);

        Page<SchoolClassDto> result = schoolClassService.getAllClasses(pageable);

        assertEquals(1, result.getTotalElements());
        assertEquals("9A", result.getContent().get(0).getClassName());
    }

    @Test
    void shouldThrowIfClassNotFound() {
        when(schoolClassRepository.existsById(99L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> schoolClassService.validateClassExists(99L));
    }
}

package com.example.school.service;

import com.example.school.dto.ScheduleItemDto;
import com.example.school.repository.ScheduleRepository;
import com.example.school.util.DtoMapper;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final SchoolClassService schoolClassService;
    private final DtoMapper dtoMapper;

    public ScheduleService(ScheduleRepository scheduleRepository, SchoolClassService schoolClassService, DtoMapper dtoMapper) {
        this.scheduleRepository = scheduleRepository;
        this.schoolClassService = schoolClassService;
        this.dtoMapper = dtoMapper;
    }

    public List<ScheduleItemDto> getClassScheduleByDate(Long classId, LocalDate date) {
        schoolClassService.validateClassExists(classId);
        DayOfWeek dayOfWeek = date.getDayOfWeek();

        return scheduleRepository.findBySchoolClassIdAndDayOfWeekOrderByStartTimeAsc(classId, dayOfWeek).stream()
                .map(dtoMapper::toScheduleItemDto)
                .collect(Collectors.toList());
    }
}

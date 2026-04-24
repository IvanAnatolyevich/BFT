package com.example.school.controller;

import com.example.school.dto.ScheduleItemDto;
import com.example.school.dto.SchoolClassDto;
import com.example.school.service.ScheduleService;
import com.example.school.service.SchoolClassService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;

@Validated
@RestController
@RequestMapping("/api/classes")
public class SchoolClassController {

    private final SchoolClassService schoolClassService;
    private final ScheduleService scheduleService;

    public SchoolClassController(SchoolClassService schoolClassService, ScheduleService scheduleService) {
        this.schoolClassService = schoolClassService;
        this.scheduleService = scheduleService;
    }

    @Operation(summary = "Get all school classes")
    @GetMapping
    public Page<SchoolClassDto> getAllClasses(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size) {
        Pageable pageable = PageRequest.of(page, size);
        return schoolClassService.getAllClasses(pageable);
    }

    @Operation(summary = "Get class schedule by date")
    @GetMapping("/{id}/schedule")
    public List<ScheduleItemDto> getClassScheduleByDate(
            @PathVariable("id") Long classId,
            @RequestParam("date") @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return scheduleService.getClassScheduleByDate(classId, date);
    }
}

package com.example.school.service;

import com.example.school.dto.ScheduleItemDto;
import com.example.school.entity.Schedule;
import com.example.school.entity.Teacher;
import com.example.school.repository.ScheduleRepository;
import com.example.school.util.DtoMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ScheduleServiceTest {

    @Mock
    private ScheduleRepository scheduleRepository;

    @Mock
    private SchoolClassService schoolClassService;

    @Mock
    private DtoMapper dtoMapper;

    @InjectMocks
    private ScheduleService scheduleService;

    @Test
    void shouldReturnScheduleByClassAndDate() {
        LocalDate date = LocalDate.of(2024, 1, 15);
        Long classId = 1L;

        Teacher teacher = new Teacher();
        teacher.setName("Иван Иванов");

        Schedule schedule = new Schedule();
        schedule.setSubject("Алгебра");
        schedule.setTeacher(teacher);
        schedule.setStartTime(LocalTime.of(8, 30));
        schedule.setEndTime(LocalTime.of(9, 15));
        schedule.setRoomNumber("101");

        ScheduleItemDto dto = new ScheduleItemDto("Алгебра", "Иван Иванов",
                LocalTime.of(8, 30), LocalTime.of(9, 15), "101");

        when(scheduleRepository.findBySchoolClassIdAndDayOfWeekOrderByStartTimeAsc(classId, DayOfWeek.MONDAY))
                .thenReturn(List.of(schedule));
        when(dtoMapper.toScheduleItemDto(schedule)).thenReturn(dto);

        List<ScheduleItemDto> result = scheduleService.getClassScheduleByDate(classId, date);

        verify(schoolClassService).validateClassExists(classId);
        assertEquals(1, result.size());
        assertEquals("Алгебра", result.get(0).getSubject());
    }
}

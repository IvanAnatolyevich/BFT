package com.example.school.util;

import com.example.school.dto.ScheduleItemDto;
import com.example.school.dto.SchoolClassDto;
import com.example.school.dto.TeacherDto;
import com.example.school.entity.Schedule;
import com.example.school.entity.SchoolClass;
import com.example.school.entity.Teacher;
import org.springframework.stereotype.Component;

@Component
public class DtoMapper {

    public TeacherDto toTeacherDto(Teacher teacher) {
        return new TeacherDto(teacher.getId(), teacher.getName(), teacher.getSubject());
    }

    public SchoolClassDto toSchoolClassDto(SchoolClass schoolClass) {
        return new SchoolClassDto(schoolClass.getId(), schoolClass.getClassName());
    }

    public ScheduleItemDto toScheduleItemDto(Schedule schedule) {
        return new ScheduleItemDto(
                schedule.getSubject(),
                schedule.getTeacher().getName(),
                schedule.getStartTime(),
                schedule.getEndTime(),
                schedule.getRoomNumber()
        );
    }
}

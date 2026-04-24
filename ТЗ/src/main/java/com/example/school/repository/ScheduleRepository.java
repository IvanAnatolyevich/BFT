package com.example.school.repository;

import com.example.school.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.DayOfWeek;
import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    List<Schedule> findBySchoolClassIdAndDayOfWeekOrderByStartTimeAsc(Long schoolClassId, DayOfWeek dayOfWeek);
}

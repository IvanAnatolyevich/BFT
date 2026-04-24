package com.example.school.util;

import com.example.school.entity.Schedule;
import com.example.school.entity.SchoolClass;
import com.example.school.entity.Teacher;
import com.example.school.repository.ScheduleRepository;
import com.example.school.repository.SchoolClassRepository;
import com.example.school.repository.TeacherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final TeacherRepository teacherRepository;
    private final SchoolClassRepository schoolClassRepository;
    private final ScheduleRepository scheduleRepository;

    public DataInitializer(TeacherRepository teacherRepository,
                           SchoolClassRepository schoolClassRepository,
                           ScheduleRepository scheduleRepository) {
        this.teacherRepository = teacherRepository;
        this.schoolClassRepository = schoolClassRepository;
        this.scheduleRepository = scheduleRepository;
    }

    @Override
    public void run(String... args) {
        if (teacherRepository.count() > 0 || schoolClassRepository.count() > 0 || scheduleRepository.count() > 0) {
            return;
        }

        Teacher mathTeacher = createTeacher("Иван Иванов", "Математика", "ivanov@school.local", "+79000000001");
        Teacher historyTeacher = createTeacher("Петр Петров", "История", "petrov@school.local", "+79000000002");
        Teacher physicsTeacher = createTeacher("Анна Смирнова", "Физика", "smirnova@school.local", "+79000000003");
        teacherRepository.saveAll(List.of(mathTeacher, historyTeacher, physicsTeacher));

        SchoolClass class9a = createClass("9А");
        SchoolClass class10b = createClass("10Б");
        SchoolClass class11v = createClass("11В");
        schoolClassRepository.saveAll(List.of(class9a, class10b, class11v));

        scheduleRepository.saveAll(List.of(
                createSchedule(DayOfWeek.MONDAY, "08:30", "09:15", "101", "Алгебра", mathTeacher, class9a),
                createSchedule(DayOfWeek.MONDAY, "09:25", "10:10", "204", "История", historyTeacher, class9a),
                createSchedule(DayOfWeek.WEDNESDAY, "10:20", "11:05", "303", "Физика", physicsTeacher, class9a),

                createSchedule(DayOfWeek.MONDAY, "08:30", "09:15", "102", "Геометрия", mathTeacher, class10b),
                createSchedule(DayOfWeek.WEDNESDAY, "09:25", "10:10", "205", "История", historyTeacher, class10b),
                createSchedule(DayOfWeek.WEDNESDAY, "10:20", "11:05", "304", "Физика", physicsTeacher, class10b),

                createSchedule(DayOfWeek.MONDAY, "11:15", "12:00", "305", "Физика", physicsTeacher, class11v),
                createSchedule(DayOfWeek.WEDNESDAY, "08:30", "09:15", "103", "Алгебра", mathTeacher, class11v),
                createSchedule(DayOfWeek.WEDNESDAY, "09:25", "10:10", "206", "История", historyTeacher, class11v)
        ));
    }

    private Teacher createTeacher(String name, String subject, String email, String phoneNumber) {
        Teacher teacher = new Teacher();
        teacher.setName(name);
        teacher.setSubject(subject);
        teacher.setEmail(email);
        teacher.setPhoneNumber(phoneNumber);
        return teacher;
    }

    private SchoolClass createClass(String className) {
        SchoolClass schoolClass = new SchoolClass();
        schoolClass.setClassName(className);
        return schoolClass;
    }

    private Schedule createSchedule(DayOfWeek dayOfWeek,
                                    String startTime,
                                    String endTime,
                                    String roomNumber,
                                    String subject,
                                    Teacher teacher,
                                    SchoolClass schoolClass) {
        Schedule schedule = new Schedule();
        schedule.setDayOfWeek(dayOfWeek);
        schedule.setStartTime(LocalTime.parse(startTime));
        schedule.setEndTime(LocalTime.parse(endTime));
        schedule.setRoomNumber(roomNumber);
        schedule.setSubject(subject);
        schedule.setTeacher(teacher);
        schedule.setSchoolClass(schoolClass);
        return schedule;
    }
}

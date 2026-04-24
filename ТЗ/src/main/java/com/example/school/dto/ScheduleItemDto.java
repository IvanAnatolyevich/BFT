package com.example.school.dto;

import java.time.LocalTime;

public class ScheduleItemDto {

    private String subject;
    private String teacherName;
    private LocalTime startTime;
    private LocalTime endTime;
    private String roomNumber;

    public ScheduleItemDto() {
    }

    public ScheduleItemDto(String subject, String teacherName, LocalTime startTime, LocalTime endTime, String roomNumber) {
        this.subject = subject;
        this.teacherName = teacherName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.roomNumber = roomNumber;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }
}

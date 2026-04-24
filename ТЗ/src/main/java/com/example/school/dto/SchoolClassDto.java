package com.example.school.dto;

public class SchoolClassDto {

    private Long id;
    private String className;

    public SchoolClassDto() {
    }

    public SchoolClassDto(Long id, String className) {
        this.id = id;
        this.className = className;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }
}

package org.example.courseswebapplication.entity;

public record DisciplineDTO(Long id, String name, Integer studyHours,
                            Long courseId, String courseName, Long teacherId,
                            String teacherSurname, String teacherName,
                            String teacherPatronymic, String teacherQualification,
                            String teacherSpecialization, Integer teacherStage) {}

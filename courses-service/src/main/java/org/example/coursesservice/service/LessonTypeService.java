package org.example.coursesservice.service;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.entity.LessonType;
import org.example.coursesservice.repository.LessonTypeRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LessonTypeService {

    private final LessonTypeRepository lessonTypeRepository;

    public Iterable<LessonType> findAllLessonTypes(){
        return lessonTypeRepository.findAll();
    }
}

package org.example.coursesservice.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CourseDTO;
import org.example.coursesservice.DTO.GroupDTO;
import org.example.coursesservice.DTO.TeacherDisciplinesDTO;
import org.example.coursesservice.DTO.TeacherLessonDTO;
import org.example.coursesservice.entity.Group;
import org.example.coursesservice.repository.GroupRepository;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.sql.Time;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GroupService {
    private  final GroupRepository groupRepository;

    public Group getGroupsByDiscipline(Long id) {
        Number results = groupRepository.findGroupByDisciplineId(id);
        Group group = groupRepository.findById(results.longValue()).get();
        return group;
    }

    public Group findGroupByLesson(Long id) {
        List<Object[]> results = groupRepository.findGroupByLessonId(id);
        if (results.isEmpty()) {
            throw new EntityNotFoundException("Group not found");
        }
        Object[] row = results.get(0);
        return new Group(
                ((Number) row[0]).longValue(),
                (String) row[1]
        );
    }
}

package org.example.coursesservice.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CreateGroupDTO;
import org.example.coursesservice.DTO.GroupDTO;
import org.example.coursesservice.DTO.TeacherDisciplinesDTO;
import org.example.coursesservice.DTO.TeacherLessonDTO;
import org.example.coursesservice.entity.Group;
import org.example.coursesservice.entity.Student;
import org.example.coursesservice.entity.User;
import org.example.coursesservice.repository.GroupRepository;
import org.example.coursesservice.repository.StudentsRepository;
import org.example.coursesservice.repository.UserRepository;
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
    private final StudentsRepository studentsRepository;
    private final UserRepository userRepository;

    public Group createGroup(CreateGroupDTO dto){

        Group group = new Group(null, dto.getName());
        this.groupRepository.save(group);

        Object[] userIds = studentsRepository.findUsersForCourse(dto.getCourseId());

        for (Object userIdObj : userIds) {
            Long userId = ((Number) userIdObj).longValue();
            Number studentExists = studentsRepository.findByUserId(userId);

            if (studentExists == null) {
                User user = userRepository.findById(userId)
                        .orElseThrow(() -> new EntityNotFoundException("User not found"));
                Student newStudent = new Student(null, group, user);
                studentsRepository.save(newStudent);
            }
        }
        return group;
    }




//    public Group getGroupsByDiscipline(Long id) {
//        Number results = groupRepository.findGroupByDisciplineId(id);
//        Group group = groupRepository.findById(results.longValue()).get();
//        return group;
//    }
//
//    public Group findGroupByLesson(Long id) {
//        List<Object[]> results = groupRepository.findGroupByLessonId(id);
//        if (results.isEmpty()) {
//            throw new EntityNotFoundException("Group not found");
//        }
//        Object[] row = results.get(0);
//        return new Group(
//                ((Number) row[0]).longValue(),
//                (String) row[1]
//        );
//    }
}

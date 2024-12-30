package org.example.coursesservice.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CourseDTO;
import org.example.coursesservice.entity.Course;
import org.example.coursesservice.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService implements CourseServiceInterface {
    private final CourseRepository courseRepository;

    @Override
    public Iterable<Course> findAllCourses() {
        return this.courseRepository.findAll();
    }

    @Override
    public Optional<Course> findCourseById(Long id) {
        return this.courseRepository.findById(id);
    }

    @Override
    public Course createCourse(String name, String description, Integer price, Integer duration){
       return this.courseRepository.save(new Course(null, name, description, price, duration));
    }

    @Override
    public void editCourse(Long id, String name, String description, Integer price, Integer duration) {
        this.courseRepository.findById(id).ifPresentOrElse(course -> {
            course.setName(name);
            course.setDescription(description);
            course.setPrice(price);
            course.setDuration(duration);
            this.courseRepository.save(course);
        }, () -> {throw new NoSuchElementException();});
    }
    public void deleteCourse(Long id) {
        this.courseRepository.deleteById(id);
    }

    public CourseDTO findAboutCourse(Long id) {
        List<Object[]> results = courseRepository.findAboutCourse(id);
        if (results.isEmpty()) {
            throw new EntityNotFoundException("Course not found");
        }

        Object[] row = results.get(0);

        // Проверяем дисциплины: если пустая строка или null, возвращаем пустой список
        List<String> disciplines = row[5] == null || ((String) row[5]).isEmpty()
                ? List.of()
                : Arrays.asList(((String) row[5]).split(", "));

        return new CourseDTO(
                ((Number) row[0]).longValue(),
                (String) row[1],
                (String) row[2],
                (Integer) row[3],
                (Integer) row[4],
                disciplines
        );
    }

}

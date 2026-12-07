package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.entity.Course;
import hu.mik.pte.prog5.zh.entity.Student;
import hu.mik.pte.prog5.zh.repository.CourseRepository;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CourseService {
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    public List<CourseDTO> listAllCourses(){
        return courseRepository.findAllByArchivedFalse().stream()
                .map(course -> modelMapper.map(course, CourseDTO.class))
                .toList();
    }

    public CourseDTO loadCourse(Long id){
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found with id" + id));
        return modelMapper.map(course, CourseDTO.class);
    }

    @Transactional
    public CourseDTO createCourse(SaveCourseDTO saveCourseDTO){
        Course course = modelMapper.map(saveCourseDTO, Course.class);
        course.setId(null);
        course.setArchived(false);
        Course savedCourse = courseRepository.save(course);
        return modelMapper.map(savedCourse, CourseDTO.class);
    }

    @Transactional
    public CourseDTO updateCourse(Long id, SaveCourseDTO dto){
        Course existing = courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found with id" + id));
        modelMapper.map(dto, existing);
        existing.setId(id);
        if(existing.getArchived() == null){
            existing.setArchived(false);
        }
        Course saved = courseRepository.save(existing);
        return modelMapper.map(saved, CourseDTO.class);
    }

    @Transactional
    public void deleteCourse(Long id){
        Course existing = courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found with id" + id));
        existing.setArchived(true);
        courseRepository.save(existing);
    }

    public List<StudentDTO> listEnrolledStudents(Long courseId){
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found with id" + courseId));
        return course.getStudents().stream()
                .map(student -> modelMapper.map(student, StudentDTO.class))
                .toList();
    }

    @Transactional
    public void enrollStudent(Long studentId, Long courseId){
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found with id" + studentId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found with id" + courseId));
        course.getStudents().add(student);
        courseRepository.save(course);
    }

    @Transactional
    public void dropStudent(Long studentId, Long courseId){
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found with id" + studentId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found with id" + courseId));
        course.getStudents().remove(student);
        courseRepository.save(course);
    }

}

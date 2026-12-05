package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.entity.Student;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import lombok.AllArgsConstructor;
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
public class StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    public List<StudentDTO> listAllStudents() {
        return studentRepository.findAll().stream()
                .map(student -> modelMapper.map(student, StudentDTO.class))
                .toList();
    }

    public StudentDTO loadStudent(Long id){
        Student student = studentRepository.findById(id).
                orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found with this id" + id));
        return modelMapper.map(student, StudentDTO.class);
    }

    @Transactional
    public StudentDTO createStudent(StudentDTO studentDTO) {
        Student student = modelMapper.map(studentDTO, Student.class);
        student.setId(null);
        Student savedStudent = studentRepository.save(student);
        return modelMapper.map(savedStudent, StudentDTO.class);
    }

    @Transactional
    public StudentDTO updateStudent(Long id, StudentDTO studentDTO) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found with this id" + id));
        modelMapper.map(studentDTO, existingStudent);
        existingStudent.setId(id);
        Student savedStudent = studentRepository.save(existingStudent);
        return modelMapper.map(savedStudent, StudentDTO.class);
    }

    @Transactional
    public void deleteStudent(Long id) {
        if(!studentRepository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found with this id" + id);
        }
        studentRepository.deleteById(id);
    }
}

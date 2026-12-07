package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@CrossOrigin("*")
@Tag(name = "Students", description = "Hallgatók kezelése")
public class StudentController {

    private final StudentService studentService;
    private final ModelMapper modelMapper;

    @GetMapping
    @Operation(summary = "Hallgatók listázása", description = "Visszaadja az összes hallgatót.")
    public List<StudentDTO> listAllStudents() {
        return studentService.listAllStudents();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Hallgató lekérdezése", description = "Visszaad egy hallgatót az azonosítója alapján.")
    public StudentDTO loadStudent(@PathVariable Long id){
        return studentService.loadStudent(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Új hallgató létrehozása", description = "Létrehoz egy új hallgatót érvényes névvel és email címmel.")
    public StudentDTO createStudent(@Valid @RequestBody StudentDTO dto){
        return studentService.createStudent(modelMapper.map(dto, SaveStudentDTO.class));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Hallgató módosítása", description = "Frissíti egy meglévő hallgató adatait az azonosítója alapján.")
    public StudentDTO editStudent(@PathVariable Long id, @Valid @RequestBody StudentDTO dto){
        return studentService.updateStudent(id, modelMapper.map(dto, SaveStudentDTO.class));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Hallgató törlése", description = "Törli a megadott hallgatót az azonosítója alapján.")
    public void deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
    }
}

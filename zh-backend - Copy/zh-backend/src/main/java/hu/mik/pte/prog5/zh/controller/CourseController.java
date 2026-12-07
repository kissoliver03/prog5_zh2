package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//Ennek kiegészítése, vagy módosítása szükséges lehet, annak függvényében, hogy mi a választott technológia
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Tag(name= "Courses", description = "Kurzusok és kurzusjelentkezések kezelése.")
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    @Operation(summary = "Kurzusok listája", description = "Visszaadja az összes nem archivált kurzust.")
    public List<CourseDTO> listAllCourses(){
        return courseService.listAllCourses();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Kurzus lekérdezése", description = "Visszaad egy kurzust az azonosítója alapján.")
    public CourseDTO loadCourse(@PathVariable Long id){
        return courseService.loadCourse(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Új kurzus létrehozása", description = "Létrehoz egy új kurzust.")
    public CourseDTO createCourse(@Valid @RequestBody SaveCourseDTO dto){
        return courseService.createCourse(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Kurzus módosítása", description = "Módosít egy meglévő kurzust az azonosítója alapján.")
    public CourseDTO editCourse(@PathVariable Long id, @Valid @RequestBody SaveCourseDTO dto){
        return courseService.updateCourse(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Kurzus archiválása", description = "Archiválja a megadott kurzust (az archived értéket true-ra állítja).")
    public void deleteCourse(@PathVariable Long id){
        courseService.deleteCourse(id);
    }

    @GetMapping("/{courseId}/students")
    @Operation(summary = "Kurzus hallgatóinak listázása", description = "Visszaadja a megadott kurzusra feliratkozott összes hallgatót.")
    public List<StudentDTO> listEnrolledStudents(@PathVariable Long courseId){
        return courseService.listEnrolledStudents(courseId);
    }

    @PutMapping("/{courseId}/students/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Hallgató felvétele kurzusra", description = "Hozzárendeli a megadott hallgatót a megadott kurzushoz.")
    public void enrollStudent(@PathVariable Long studentId, @PathVariable Long courseId){
        courseService.enrollStudent(studentId, courseId);
    }

    @DeleteMapping("/{courseId}/students/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Hallgató leadása kurzusról", description = "Megszünteti a hallgató és a kurzus közötti hozzárendelést.")
    public void dropStudent(@PathVariable Long studentId, @PathVariable Long courseId){
        courseService.dropStudent(studentId, courseId);
    }
}

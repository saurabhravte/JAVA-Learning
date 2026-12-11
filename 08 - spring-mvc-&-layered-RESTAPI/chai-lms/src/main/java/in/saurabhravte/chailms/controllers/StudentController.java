package in.saurabhravte.chailms.controllers;

import in.saurabhravte.chailms.dtos.StudentDTO;
import in.saurabhravte.chailms.entities.StudentEntity;
import in.saurabhravte.chailms.repositories.StudentRepository;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    private final StudentRepository studentRepository;

    StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/rollnumber")
    public String getRollNumber() {
        return "CSE20261234";
    }

    @GetMapping("/students/{studentId}")
    public StudentEntity getStudentById(@PathVariable Long studentId) {
        return studentRepository.findById(studentId).orElse(null);
    }

    @GetMapping("/students")
    public String getStudent(
            @RequestParam(required = false) Integer age,
            @RequestParam(required = false) String sortBy
    ) {
        return "Student details, age:: " + age + " sort by :: " + sortBy;
    }

    @PostMapping("/students")
    public StudentDTO createStudent(@RequestBody StudentDTO student) {

        // DTO -> Entity
        StudentEntity entity = new StudentEntity(
                null,
                student.getName(),
                student.getEmail(),
                student.getAge(),
                student.getDateOfJoining(),
                student.getIsActive()
        );

        StudentEntity saved = studentRepository.save(entity);

        // Entity -> DTO
        return new StudentDTO(
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                saved.getAge(),
                saved.getDateOfJoining(),
                saved.getIsActive()
        );
    }

    @PutMapping("/students/{studentId}")
    public String updateStudent(@PathVariable Long studentId) {
        return "Student updated";
    }

    @PatchMapping("/students/{studentId}")
    public String patchStudentDetails(@PathVariable Long studentId) {
        return "Student details patched";
    }

    @DeleteMapping("/students/{studentId}")
    public String deleteStudent(@PathVariable Long studentId) {
        return "Student deleted";
    }
}
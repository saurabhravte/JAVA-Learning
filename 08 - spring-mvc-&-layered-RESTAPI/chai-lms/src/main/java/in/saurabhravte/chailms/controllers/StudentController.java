package in.saurabhravte.chailms.controllers;

import in.saurabhravte.chailms.dtos.StudentDTO;
import in.saurabhravte.chailms.entities.StudentEntity;
import in.saurabhravte.chailms.repositories.StudentRepository;
import in.saurabhravte.chailms.services.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    private final StudentService studentService;

    StudentController(StudentService studentService) {
        this.studentService = studentService;
    }




    @GetMapping("/students/{studentId}")
    public StudentDTO getStudentById(@PathVariable Long studentId) {
        return  studentService.getStudentById(studentId);

    }

    @GetMapping("/students")
    public List<StudentDTO> getStudent( ) {
        return studentService.getAllStudents();
    }

    @PostMapping("/students")
    public StudentDTO createStudent(@RequestBody StudentEntity student) {
        return studentService.createStudent(student);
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
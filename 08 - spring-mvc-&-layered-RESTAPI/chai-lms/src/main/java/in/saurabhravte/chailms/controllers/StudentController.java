package in.saurabhravte.chailms.controllers;

import in.saurabhravte.chailms.dtos.StudentDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
//import java.util.List;

@RestController
public class StudentController {

    @GetMapping("/rollnumber")
    public String getRollNumber(){
        return "CSE20261234";
    }

    @GetMapping("/students/{studentId}")
    public StudentDTO getStudentById(
            @PathVariable Long studentId
    ){
        return new StudentDTO(studentId,"Saurabh","saurabh@gmail.com", 25, LocalDate.of(2019,12,1),true);
    }

    @GetMapping("/students")
    public String getStudent(
            @RequestParam(required = false) Integer age,
            @RequestParam(required = false) String sortBy
    ){
        return "Student deatails, age:: " + age + " sort by :: " + sortBy;
    }

    @PostMapping("/students")
    public StudentDTO createStudent(
            @RequestBody StudentDTO student
    ){
        student.setId(123L);
        return student;
    }

    @PutMapping
    public String updateStudent(){
        return "Student updated";
    }

    @PatchMapping
    public String patchStudentDetails(){
        return "Student details patched";
    }

    @DeleteMapping 
    public String deleteStudent(){
        return "Student deleted";
    }


}

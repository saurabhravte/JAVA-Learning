package in.saurabhravte.chailms.services;

import in.saurabhravte.chailms.dtos.StudentDTO;
import in.saurabhravte.chailms.entities.StudentEntity;
import in.saurabhravte.chailms.repositories.StudentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    StudentService(StudentRepository studentRepository, ModelMapper modelMapper) {
        this.studentRepository = studentRepository;
        this.modelMapper = new ModelMapper();
    }

    public StudentDTO getStudentById(Long studentId) {
        StudentEntity studentEntity =   studentRepository.findById(studentId).orElse(null);

        return modelMapper.map(studentEntity, StudentDTO.class);
    }

    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll().stream().map(StudentEntity studentEnity -> modelMapper.map(studentEnity, StudentDTO.class)).toList();
    }

    public StudentDTO createStudent(@RequestBody StudentEntity student) {
       StudentEntity studentEntity = studentRepository.save(student);

       return modelMapper.map(studentEntity, StudentDTO.class);
    }
}

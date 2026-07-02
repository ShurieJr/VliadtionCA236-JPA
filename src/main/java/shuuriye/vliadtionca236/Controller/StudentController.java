package shuuriye.vliadtionca236.Controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import shuuriye.vliadtionca236.Model.Student;
import shuuriye.vliadtionca236.Service.StudentService;
import shuuriye.vliadtionca236.Validation.ValidationGroup;
import shuuriye.vliadtionca236.dto.CreateRequestdto;
import shuuriye.vliadtionca236.dto.StudentRequest;
import shuuriye.vliadtionca236.dto.StudentResponse;
import shuuriye.vliadtionca236.dto.UpdateRequestDto;

import java.util.Collection;

@RestController   // json format
@Validated
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    //endpoints
    @GetMapping
    public Collection<StudentResponse> getStudents(){
        return studentService.getAllStudents();
    }

    @GetMapping("{id}")
    public StudentResponse getStudent(@PathVariable
                                          @Positive(message="id must be positive")
                                          Long id){
        return studentService.getStudentById(id);
    }

    @PostMapping
    public void addStudent(@Validated(ValidationGroup.Create.class)
                                          @RequestBody StudentRequest student){
         studentService.addStudent(student);
    }

    @DeleteMapping("{id}")
    public void deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
    }

    @PutMapping
    public void updateStudent(@Validated(ValidationGroup.Update.class)
                                             @RequestBody StudentRequest student){
         studentService.updateStudent(student);
    }
}

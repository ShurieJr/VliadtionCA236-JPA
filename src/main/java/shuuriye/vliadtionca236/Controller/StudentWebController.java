package shuuriye.vliadtionca236.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import shuuriye.vliadtionca236.Service.StudentService;
import shuuriye.vliadtionca236.Validation.ValidationGroup;
import shuuriye.vliadtionca236.dto.CreateRequestdto;
import shuuriye.vliadtionca236.dto.StudentRequest;
import shuuriye.vliadtionca236.dto.StudentResponse;

@Controller
@RequestMapping("/student")
public class StudentWebController {
    private final StudentService service;

    public StudentWebController(StudentService service) {
        this.service = service;
    }

    @GetMapping   //root url
    public String getIndex(Model model){
        model.addAttribute(
                "message" ,
                "Welcome to Student Management System. CA236" );
        model.addAttribute("students" , service.getAllStudents());
        return "index";  //page name - view
    }
    @PostMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id){
        service.deleteStudent(id);
        return "redirect:/student";
    }
    //show registration page
    @GetMapping("/new")
    public String showRegisterPage(Model model){
        model.addAttribute("student" , new StudentRequest());
        return "registration";
    }

    @PostMapping("/register")
    public String registerStudent(@Validated(ValidationGroup.Create.class)
            @ModelAttribute("student") StudentRequest studentReq ,
                                  BindingResult result){
        if(result.hasErrors()){
            return "registration";
        }
        service.addStudent(studentReq);
        return "redirect:/student";
    }

    //Show update page
    @GetMapping("/edit/{id}")
    public String showEditPage(@PathVariable Long id , Model model){
        StudentResponse student = service.getStudentById(id);
        model.addAttribute("student" , student);
        return "update";
    }

    //update Student details
    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id ,
                                @Validated(ValidationGroup.Update.class)
                                @ModelAttribute("student") StudentRequest std,
                                BindingResult result){
        if(result.hasErrors()){
            return "update";
        }
        std.setId(id);
        service.updateStudent(std);
        return "redirect:/student";
    }

}

package shuuriye.vliadtionca236.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import shuuriye.vliadtionca236.Model.Address;
import shuuriye.vliadtionca236.Model.Student;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class StudentResponse {   //response dto
    private Long id;
    private String name;
    private String email;
    private int age;
    private  Address address;
    private List<String> courses;

    //student entity -> to -> response dto
    public static StudentResponse from(Student student){
        Address add = new Address();
        add.setCity(student.getAddress().getCity());
        add.setStreet(student.getAddress().getStreet());
        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getAge(),
               add,
                student.getCourses()
        );
    }

    public static Collection<StudentResponse> from(Collection<Student> students){
//        return students.stream().map(StudentResponse::from).toList();
        List<StudentResponse> studentResponses = new ArrayList<>();

        for(Student student : students){
            studentResponses.add(StudentResponse.from(student));
        }

        return studentResponses;
    }


}

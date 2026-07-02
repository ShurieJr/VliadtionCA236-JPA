package shuuriye.vliadtionca236.Service;

import org.springframework.stereotype.Service;
import shuuriye.vliadtionca236.Model.Address;
import shuuriye.vliadtionca236.Model.Student;
import shuuriye.vliadtionca236.Repository.StudentRepository;
import shuuriye.vliadtionca236.dto.CreateRequestdto;
import shuuriye.vliadtionca236.dto.StudentRequest;
import shuuriye.vliadtionca236.dto.StudentResponse;
import shuuriye.vliadtionca236.dto.UpdateRequestDto;

import java.util.Collection;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
//    private Map<Long , Student> students = new ConcurrentHashMap<>();
//    private AtomicLong idGenerator = new AtomicLong(0);

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    //operations
    public StudentResponse getStudentById(Long id){
        Student std = repo.findById(id).orElse(null);
        return StudentResponse.from(std) ;
    }

    public Collection<StudentResponse> getAllStudents(){
        Collection<Student> students = repo.findAll();
        return  StudentResponse.from(students);
    }

    public void addStudent(StudentRequest student){
//       Long id  = idGenerator.incrementAndGet();

       Student newStudent = new Student();

       Address address = new Address();
       address.setCity(student.getAddress().getCity());
       address.setStreet(student.getAddress().getStreet());

       newStudent.setName(student.getName());
       newStudent.setEmail(student.getEmail());
       newStudent.setAge(student.getAge());
       newStudent.setAddress(address);
       newStudent.setCourses(student.getCourses());
        newStudent.setPasscode( "@2026" );
        newStudent.setCreatedAt(new Date());
        newStudent.setUpdatedAt(new Date());

        repo.save(newStudent);
    }
    public void updateStudent(StudentRequest student){
        Student studentToUpdate = repo.findById(student.getId()).orElse(null);

        if(studentToUpdate != null){
            studentToUpdate.setName(student.getName());
            studentToUpdate.setEmail(student.getEmail());
            studentToUpdate.setAge(student.getAge());
            studentToUpdate.setUpdatedAt(new Date());
        }

        repo.save(studentToUpdate);
    }
    public void deleteStudent(Long id){
      repo.deleteById(id);
    }




}

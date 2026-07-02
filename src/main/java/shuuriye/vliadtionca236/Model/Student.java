package shuuriye.vliadtionca236.Model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

@Entity
@Table(name= "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false , unique = true)
    private String email;
    @Column(nullable = false)
    private int age;

    @Embedded
    private Address address =new Address() ;

//    @OneToMany(cascade = CascadeType.ALL)
//    @JoinColumn(name="id")
    @Column(nullable = false)
    private List<String> courses = new ArrayList<>();

    @Column(nullable = false)
    private String passcode;

    @Column(nullable = false)

    private Date createdAt;
    @Column(nullable = false)
    private Date updatedAt;
}

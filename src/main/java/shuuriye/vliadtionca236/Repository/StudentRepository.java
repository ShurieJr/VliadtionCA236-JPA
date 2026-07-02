package shuuriye.vliadtionca236.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import shuuriye.vliadtionca236.Model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student , Long> {
}

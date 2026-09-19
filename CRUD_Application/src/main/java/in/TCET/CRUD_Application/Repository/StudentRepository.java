package in.TCET.CRUD_Application.Repository;

import in.TCET.CRUD_Application.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByIdAndDeletedIsFalse(Long id);

    List<Student> findByDeletedIsFalse() ;

    boolean existsByEmail(String email) ;

    boolean existsByRollNo(Integer RollNo) ;
}

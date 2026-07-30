package in.dynamos.crudSpringBootDemo.Repository;

import in.dynamos.crudSpringBootDemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;


public interface StudentRepository extends JpaRepository<Student ,Long> {
    Optional<Student> findByIdAndDeletedIsFalse(Long id);
    List<Student> findByDeletedFalse();
}

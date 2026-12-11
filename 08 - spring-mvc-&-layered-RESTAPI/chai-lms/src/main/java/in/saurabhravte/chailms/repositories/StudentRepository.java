package in.saurabhravte.chailms.repositories;

import in.saurabhravte.chailms.entities.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity,Long> {

}

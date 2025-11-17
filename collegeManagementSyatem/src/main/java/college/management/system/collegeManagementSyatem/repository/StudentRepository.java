package college.management.system.collegeManagementSyatem.repository;

import college.management.system.collegeManagementSyatem.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {

}

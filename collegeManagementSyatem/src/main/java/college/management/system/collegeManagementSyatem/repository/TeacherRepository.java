package college.management.system.collegeManagementSyatem.repository;

import college.management.system.collegeManagementSyatem.entity.TeacherEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<TeacherEntity, Long> {

}

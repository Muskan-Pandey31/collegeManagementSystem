package college.management.system.collegeManagementSyatem.service;

import college.management.system.collegeManagementSyatem.dto.CreateNewStudentDTO;
import college.management.system.collegeManagementSyatem.dto.StudentDTO;
import college.management.system.collegeManagementSyatem.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

public interface StudentService {
    public List<StudentDTO> getAll();
    public StudentDTO getStudentById(Long id);
    public StudentDTO createNewStudentDetails(CreateNewStudentDTO createNewStudentDTO);

    void deleteStudentById(Long id);

    StudentDTO updateStudentDetails(Long id, CreateNewStudentDTO createNewStudentDTO);

    StudentDTO updateStudentPartialDetails(Long id, Map<String, Object> update);
}

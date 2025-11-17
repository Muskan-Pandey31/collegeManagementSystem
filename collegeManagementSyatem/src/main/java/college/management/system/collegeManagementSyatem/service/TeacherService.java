package college.management.system.collegeManagementSyatem.service;

import college.management.system.collegeManagementSyatem.dto.CreateNewTeacherDTO;
import college.management.system.collegeManagementSyatem.dto.TeacherDTO;

import java.util.List;
import java.util.Map;

public interface TeacherService {
    List<TeacherDTO> getAll();

    TeacherDTO getById(Long id);

    TeacherDTO createNewTeacherDetails(CreateNewTeacherDTO createNewTeacherDTO);

    void deleteById(Long id);

    TeacherDTO updateTeacherDetails(Long id, CreateNewTeacherDTO createNewTeacherDTO);

    TeacherDTO updateTeacherPartialDetail(Long id, Map<String, Object> update);

}

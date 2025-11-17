package college.management.system.collegeManagementSyatem.service;

import college.management.system.collegeManagementSyatem.dto.CreateNewStudentDTO;
import college.management.system.collegeManagementSyatem.dto.StudentDTO;
import college.management.system.collegeManagementSyatem.entity.StudentEntity;
import college.management.system.collegeManagementSyatem.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImplementation implements StudentService {
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDTO> getAll() {
        List<StudentEntity> studentEntity = studentRepository.findAll();
        List<StudentDTO> studentDTOList = studentEntity
                .stream()
                .map(student -> (modelMapper.map(student, StudentDTO.class)))
                .toList();
        return studentDTOList;
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        StudentEntity studentEntity = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Couldn't Found The Student By This Id: " + id));
        return modelMapper.map(studentEntity, StudentDTO.class);
    }

    @Override
    public StudentDTO createNewStudentDetails(CreateNewStudentDTO createNewStudentDTO) {
        StudentEntity studentEntity = modelMapper.map(createNewStudentDTO, StudentEntity.class);
        StudentEntity saveStudentEntity = studentRepository.save(studentEntity);
        return modelMapper.map(saveStudentEntity, StudentDTO.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Couldn't Found The Student By This Id: " + id);
        }

        studentRepository.deleteById(id);

    }

    @Override
    public StudentDTO updateStudentDetails(Long id, CreateNewStudentDTO createNewStudentDTO) {
        StudentEntity studentEntity = studentRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Couldn't Found The Student By This Id: " + id));
        modelMapper.map(createNewStudentDTO, studentEntity);
        StudentEntity updatedStudentDetails = studentRepository.save(studentEntity);
        return modelMapper.map(updatedStudentDetails, StudentDTO.class);
    }

    @Override
    public StudentDTO updateStudentPartialDetails(Long id, Map<String, Object> update) {
        StudentEntity studentEntity = studentRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Couldn't Found The Student By This Id: " + id));
        update.forEach((field, value) -> {
                    switch (field) {
                        case "firstName":
                            studentEntity.setFirstName((String) value);
                            break;

                        case "lastName":
                            studentEntity.setLastName((String) value);
                            break;

                        case "email":
                            studentEntity.setEmail((String) value);
                            break;

                        default:
                            throw new IllegalStateException("Unexpected value: " + field);
                    }
                }
        );

        StudentEntity updatedStudentDetails = studentRepository.save(studentEntity);
        return modelMapper.map(updatedStudentDetails, StudentDTO.class);
    }
}

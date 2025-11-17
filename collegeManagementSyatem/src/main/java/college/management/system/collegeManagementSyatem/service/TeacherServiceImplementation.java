package college.management.system.collegeManagementSyatem.service;

import college.management.system.collegeManagementSyatem.dto.CreateNewTeacherDTO;
import college.management.system.collegeManagementSyatem.dto.TeacherDTO;
import college.management.system.collegeManagementSyatem.entity.TeacherEntity;
import college.management.system.collegeManagementSyatem.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TeacherServiceImplementation implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<TeacherDTO> getAll() {
        List<TeacherEntity> teacherEntities = teacherRepository.findAll();
        List<TeacherDTO> teacherDTOList = teacherEntities.stream()
                .map(Teacher -> new TeacherDTO(Teacher.getId(), Teacher.getFirstName(), Teacher.getLastName(), Teacher.getEmail(), Teacher.getSalary(), Teacher.getContact()))
                .toList();
        return teacherDTOList;
    }

    @Override
    public TeacherDTO getById(Long id) {
        TeacherEntity teacherEntity = teacherRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("This id doesn't exist in our database: " + id));
//        TeacherDTO teacherDTO = modelMapper.map(teacherEntity, TeacherDTO.class);
//        Or we can return directly:-

        return modelMapper.map(teacherEntity, TeacherDTO.class);
    }

    @Override
    public TeacherDTO createNewTeacherDetails(CreateNewTeacherDTO createNewTeacherDTO) {
        TeacherEntity teacherEntity = modelMapper.map(createNewTeacherDTO, TeacherEntity.class);
        TeacherEntity saveTeacherEntity = teacherRepository.save(teacherEntity);
        return modelMapper.map(saveTeacherEntity, TeacherDTO.class);

    }

    @Override
    public void deleteById(Long id) {
        if (!teacherRepository.existsById(id)) {
            throw new IllegalArgumentException("Teacher doesn't exist by this id: " + id);
        }

        teacherRepository.deleteById(id);

    }

    @Override
    public TeacherDTO updateTeacherDetails(Long id, CreateNewTeacherDTO createNewTeacherDTO) {
        TeacherEntity teacherEntity = teacherRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("This id doesn't exist in our database: " + id));
        modelMapper.map(createNewTeacherDTO, teacherEntity);
        TeacherEntity saveNewTeacherDetails = teacherRepository.save(teacherEntity);
        return modelMapper.map(saveNewTeacherDetails, TeacherDTO.class);

    }

    @Override
    public TeacherDTO updateTeacherPartialDetail(Long id, Map<String, Object> update) {
        TeacherEntity teacherEntity = teacherRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("This id doesn't exist in our database: " + id));
        update.forEach((field, value) -> {
                    switch (field) {
                        case "firstName":
                            teacherEntity.setFirstName((String) value);
                            break;

                        case "lastName":
                            teacherEntity.setLastName((String) value);
                            break;

                        case "email":
                            teacherEntity.setEmail((String) value);
                            break;

                        case "Salary":
                            teacherEntity.setSalary((Double) value);
                            break;

                        case "contact":
                            teacherEntity.setContact((String) value);
                            break;

                        default:
                            throw new IllegalStateException("Unexpected value: " + field);
                    }
                }

        );
        TeacherEntity saveNewTeacherDetails = teacherRepository.save(teacherEntity);
        return modelMapper.map(saveNewTeacherDetails, TeacherDTO.class);
    }
}

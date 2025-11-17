package college.management.system.collegeManagementSyatem.service;

import college.management.system.collegeManagementSyatem.dto.CreateStaffDTO;
import college.management.system.collegeManagementSyatem.dto.StaffDTO;
import college.management.system.collegeManagementSyatem.entity.StaffEntity;
import college.management.system.collegeManagementSyatem.repository.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StaffServiceImplementation implements StaffService {
    private final StaffRepository staffRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StaffDTO> getAllStaffDetails() {
        List<StaffEntity> staffEntity = staffRepository.findAll();
        List<StaffDTO> staffDTOList = staffEntity.stream()
                .map(staff -> new StaffDTO(staff.getId(), staff.getName(), staff.getEmail()))
                .toList();
        return staffDTOList;
    }

    @Override
    public StaffDTO getStaffDetailsById(Long id) {
        StaffEntity staffEntity = staffRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Staff doesn't exist with this id: " + id));
        return modelMapper.map(staffEntity, StaffDTO.class);
    }

    @Override
    public StaffDTO createStaffDetails(CreateStaffDTO createStaffDTO) {
        StaffEntity staffEntity = modelMapper.map(createStaffDTO, StaffEntity.class);
        staffEntity = staffRepository.save(staffEntity);
        return modelMapper.map(staffEntity, StaffDTO.class);

    }

    @Override
    public void deleteStaffDetailsById(Long id) {
        if (!staffRepository.existsById(id)) {
            throw new IllegalArgumentException("Staff doesn't exist by this id: " + id);
        }

        staffRepository.deleteById(id);

    }

    @Override
    public StaffDTO updateStaffAllDetails(Long id, CreateStaffDTO createStaffDTO) {
        StaffEntity staffEntity = staffRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Staff doesn't exist by this id: " + id));
        modelMapper.map(createStaffDTO, staffEntity);
        StaffEntity saveStaffEntity = staffRepository.save(staffEntity);
        return modelMapper.map(saveStaffEntity, StaffDTO.class);
    }

    @Override
    public StaffDTO updateStaffPartialDetails(Long id, Map<String, Object> update) {
        StaffEntity staffEntity = staffRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Staff doesn't exist by this id: " + id));
        update.forEach((field, value) -> {
            switch (field){
                case "name":
                    staffEntity.setName((String)value);
                    break;

                case "email":
                    staffEntity.setEmail((String) value);
                    break;

                default:
                    throw new IllegalStateException("Unexpected value: " + field);
            }
        });

        StaffEntity saveStaffEntity = staffRepository.save(staffEntity);
        return modelMapper.map(saveStaffEntity, StaffDTO.class);

    }
}

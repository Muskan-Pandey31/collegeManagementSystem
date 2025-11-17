package college.management.system.collegeManagementSyatem.service;

import college.management.system.collegeManagementSyatem.dto.CreateStaffDTO;
import college.management.system.collegeManagementSyatem.dto.StaffDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

public interface StaffService {

    List<StaffDTO> getAllStaffDetails();

    StaffDTO getStaffDetailsById(Long id);

    StaffDTO createStaffDetails(CreateStaffDTO createStaffDTO);

    void deleteStaffDetailsById(Long id);

    StaffDTO updateStaffAllDetails(Long id, CreateStaffDTO createStaffDTO);

    StaffDTO updateStaffPartialDetails(Long id, Map<String, Object> update);
}

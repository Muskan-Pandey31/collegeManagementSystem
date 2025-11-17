package college.management.system.collegeManagementSyatem.controller;

import college.management.system.collegeManagementSyatem.dto.CreateStaffDTO;
import college.management.system.collegeManagementSyatem.dto.StaffDTO;
import college.management.system.collegeManagementSyatem.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/staffDetails")
public class StaffController {
    private final StaffService staffService;
    private final ModelMapper modelMapper;

    @GetMapping("/staffAllDetails")
    public ResponseEntity<List<StaffDTO>> getAllStaffDetails() {
        return ResponseEntity.ok(staffService.getAllStaffDetails());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StaffDTO> getStaffDetailsById(@PathVariable Long id){
        return ResponseEntity.ok(staffService.getStaffDetailsById(id));
    }

    @PostMapping
    public ResponseEntity<StaffDTO> createStaffDetails(@RequestBody CreateStaffDTO createStaffDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(staffService.createStaffDetails(createStaffDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<StaffDTO> deleteStaffDetailsById(@PathVariable Long id){
        staffService.deleteStaffDetailsById(id);
        return ResponseEntity.noContent().build();
    }


    @PutMapping("/{id}")
    public ResponseEntity<StaffDTO> updateStaffAllDetails(@PathVariable Long id, @RequestBody CreateStaffDTO createStaffDTO){
        return ResponseEntity.ok(staffService.updateStaffAllDetails(id, createStaffDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StaffDTO> updateStaffPartialDetails(@PathVariable Long id, @RequestBody Map<String, Object> update){
        return ResponseEntity.ok(staffService.updateStaffPartialDetails(id, update));
    }
}

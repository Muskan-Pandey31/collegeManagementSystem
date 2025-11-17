package college.management.system.collegeManagementSyatem.controller;

import college.management.system.collegeManagementSyatem.dto.CreateNewTeacherDTO;
import college.management.system.collegeManagementSyatem.dto.TeacherDTO;
import college.management.system.collegeManagementSyatem.service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/teacherDetails")
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping("/getAll")
    public ResponseEntity<List<TeacherDTO>> getAll() {
//        return teacherService.getAll();
//        return ResponseEntity.status(HttpStatus.OK).body(teacherService.getAll());
        return ResponseEntity.ok(teacherService.getAll());

    }


    @GetMapping("/{id}")
    public ResponseEntity<TeacherDTO> getById(@PathVariable Long id) {
//        return teacherService.getById(id);
        return ResponseEntity.ok(teacherService.getById(id));

    }

    @PostMapping
    public ResponseEntity<TeacherDTO> createNewTeacherDetails(@RequestBody @Valid CreateNewTeacherDTO createNewTeacherDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(teacherService.createNewTeacherDetails(createNewTeacherDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        teacherService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<TeacherDTO> updateTeacherAllDetails(@PathVariable Long id, @RequestBody CreateNewTeacherDTO createNewTeacherDTO){
        return ResponseEntity.ok(teacherService.updateTeacherDetails(id, createNewTeacherDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TeacherDTO> updateTeacherPartialDetail(@PathVariable Long id, @RequestBody Map<String, Object> update){
        return ResponseEntity.ok(teacherService.updateTeacherPartialDetail(id, update));

    }
}

package college.management.system.collegeManagementSyatem.controller;

import college.management.system.collegeManagementSyatem.dto.CreateNewStudentDTO;
import college.management.system.collegeManagementSyatem.dto.StudentDTO;
import college.management.system.collegeManagementSyatem.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/studentDetails")
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/getAll")
    public ResponseEntity<List<StudentDTO>> getAll() {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));

    }

    @PostMapping
    public ResponseEntity<StudentDTO> createNewStudentDetails(@RequestBody @Valid CreateNewStudentDTO createNewStudentDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudentDetails(createNewStudentDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable Long id) {
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();

    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudentDetails(@PathVariable Long id, @RequestBody CreateNewStudentDTO createNewStudentDTO){
        return ResponseEntity.ok(studentService.updateStudentDetails(id, createNewStudentDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudentPartialDetails(@PathVariable Long id, @RequestBody Map<String, Object> update){
        return ResponseEntity.ok(studentService.updateStudentPartialDetails(id, update));
    }
}

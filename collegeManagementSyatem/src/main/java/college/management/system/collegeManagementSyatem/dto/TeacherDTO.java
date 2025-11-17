package college.management.system.collegeManagementSyatem.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class TeacherDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Double salary;
    private String contact;
}

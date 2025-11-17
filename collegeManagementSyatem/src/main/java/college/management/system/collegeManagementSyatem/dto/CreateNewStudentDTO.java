package college.management.system.collegeManagementSyatem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CreateNewStudentDTO {

    @NotNull(message = "FirstName is required")
    @Size(min = 3, max = 11)
    private String firstName;

    @NotNull(message = "LastName is required")
    @Size(min = 3, max = 11)
    private String lastName;

    @Email
    @NotNull(message = "Email is required")
    private String email;
}

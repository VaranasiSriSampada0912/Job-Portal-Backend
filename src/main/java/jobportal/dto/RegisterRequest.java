package jobportal.dto;

import jakarta.validation.constraints.*;
import jobportal.entity.Role;
import lombok.Data;


@Data
public class RegisterRequest {
    @NotBlank
    private String name;
    @Email
    private String email;
    @Size(min=6)
    private String password;
    @NotNull
    private Role role;
}

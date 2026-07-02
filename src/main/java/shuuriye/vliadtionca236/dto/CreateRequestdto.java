package shuuriye.vliadtionca236.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateRequestdto {
    @NotBlank(message = "Name is required")
    @Size(min = 3, message = "Name must be minimum 3 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotNull(message = "Age is required")
    @Min(value = 15, message = "Age must be at least 15")
    @Max(value = 100, message = "Age must be at most 100")
    private int age;

//nested object
    @Valid
   @NotNull(message = "address is required")
    private AddressRequest address ;

    @NotEmpty(message="at least one course is required")
    private List<@NotBlank(message="invalid course name") String > courses;
}

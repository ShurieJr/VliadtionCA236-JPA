package shuuriye.vliadtionca236.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import shuuriye.vliadtionca236.Validation.StudentEmail;
import shuuriye.vliadtionca236.Validation.ValidationGroup;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class StudentRequest {

    @Null(message="id is not required when creating studnet" , groups=ValidationGroup.Create.class)
    @NotNull(message = "ID is required" , groups= ValidationGroup.Update.class)
    @Positive(message = "ID must be positive", groups= ValidationGroup.Update.class)
    private Long id;

    @NotBlank(message = "Name is required" ,
            groups={ValidationGroup.Update.class , ValidationGroup.Create.class})
    @Size(min = 3, message = "Name must be minimum 3 characters" ,
            groups={ValidationGroup.Update.class , ValidationGroup.Create.class})
    private String name;

    @NotBlank(message = "Email is required",
            groups={ValidationGroup.Update.class , ValidationGroup.Create.class})
    @Email(message = "Invalid email format",
            groups={ValidationGroup.Update.class , ValidationGroup.Create.class})
    @StudentEmail( groups={ValidationGroup.Update.class , ValidationGroup.Create.class})
    private String email;

    @NotNull(message = "Age is required",
            groups={ValidationGroup.Update.class , ValidationGroup.Create.class})
    @Min(value = 15, message = "Age must be at least 15",
            groups={ValidationGroup.Update.class , ValidationGroup.Create.class})
    @Max(value = 100, message = "Age must be at most 100",
            groups={ValidationGroup.Update.class , ValidationGroup.Create.class})
    private int age;

    //nested object
    @Valid
    @NotNull(message = "address is required",
            groups={ValidationGroup.Update.class , ValidationGroup.Create.class})
    private AddressRequest address ;

    @NotEmpty(message="at least one course is required",
            groups={ValidationGroup.Update.class , ValidationGroup.Create.class})
    private List<@NotBlank(message="invalid course name",
            groups={ValidationGroup.Update.class , ValidationGroup.Create.class}) String > courses;
}

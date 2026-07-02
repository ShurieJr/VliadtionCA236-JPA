package shuuriye.vliadtionca236.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import shuuriye.vliadtionca236.Validation.ValidationGroup;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AddressRequest {
    @NotBlank(message = "city is required" ,
    groups = {ValidationGroup.Create.class , ValidationGroup.Update.class})
    private String city;
    @NotBlank(message = "street is required" ,
            groups = {ValidationGroup.Create.class , ValidationGroup.Update.class})
    private String street;
}

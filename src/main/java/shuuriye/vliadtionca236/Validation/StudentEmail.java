package shuuriye.vliadtionca236.Validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = StudentEmailValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface StudentEmail {

    String message() default
            "invalid student email , email must end with just.edu.so ";
    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
 }

package customAnnotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.ashok.customAnnotationHandlers.GenderValidator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
//@Documented // used include this annotation in javaDoc
@Constraint(validatedBy = GenderValidator.class)
public @interface ValidateGender {
	
	public String message() default "Invalid Gender, It should be Male, female or other";
	
	Class<?>[] groups() default { };
	Class<? extends Payload>[] payload() default { };

}

package com.ashok.customAnnotationHandlers;

import customAnnotations.ValidateGender;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class GenderValidator implements ConstraintValidator<ValidateGender, String> {

	@Override
	public boolean isValid(String gender, ConstraintValidatorContext context) {
		if(gender.equalsIgnoreCase("male") || gender.equalsIgnoreCase("female") || gender.equalsIgnoreCase("other")) 
			return true;
		else
			return false;
			
	}

}

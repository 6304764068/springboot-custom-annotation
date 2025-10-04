package com.ashok.dto;

import customAnnotations.ValidateGender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class UserRequest {
	
	private int id;
	@Email(message = "invalid email Id")
	private String email;
	@NotNull(message = "mobile cannot be null")
	@NotBlank(message = "mobile canot be blank")
	private String mobile;
	@NotNull(message = "Name cannot be null")
	@NotBlank(message = "Name canot be blank")
	private String name;
	@ValidateGender
	private String gender;
	@Min(value = 18, message = "age cannot be less then 18")
	@Max(value = 65, message= "age cannot be greater then 65")
	private int age;

}

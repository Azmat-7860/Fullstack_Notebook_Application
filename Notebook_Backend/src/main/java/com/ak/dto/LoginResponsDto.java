package com.ak.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponsDto {
	@NonNull
	private Integer userId;
	@NonNull
	private String userName;
	@NonNull
	private String userEmail;
	@NonNull
	private String token;
	
}

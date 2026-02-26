package com.ak.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsersDTO {
	@NonNull
	@JsonProperty("name")
	private String userName;
	@NonNull
	@JsonProperty("gmail")
	private String userEmail;
	@NonNull
	@JsonProperty("password")
	private String userPassword;
	@NonNull
	@JsonProperty("role")
	private String userRole;
}

package com.ak.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ak.dto.LoginDTO;
import com.ak.dto.LoginResponsDto;
import com.ak.dto.UsersDTO;
import com.ak.security.JwtUtil;
import com.ak.service.IUserMgmtService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	@Autowired
	private IUserMgmtService userService;
	
	@Autowired
	private JwtUtil jwtUtil;

	@PostMapping("/register")
	public ResponseEntity<String> registerUser(@RequestBody UsersDTO user) {
//		System.out.println(user);
		String msg = userService.userRegister(user);
		return new ResponseEntity<String>(msg, HttpStatus.OK);
	}
	

	@PostMapping("/login")
	public ResponseEntity<LoginResponsDto> login(@RequestBody LoginDTO dto) {
		System.out.println(dto);
		LoginResponsDto loginData = userService.userLogin(dto);
	    // Step 1 : this call the jwtutil class generate token
	    String token = jwtUtil.generateToken(dto.getUserEmail());
	    loginData.setToken(token);
	    return ResponseEntity.ok(loginData);
	}
}

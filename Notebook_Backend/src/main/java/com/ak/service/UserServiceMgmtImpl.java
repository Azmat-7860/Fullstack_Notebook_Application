package com.ak.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ak.dto.LoginDTO;
import com.ak.dto.LoginResponsDto;
import com.ak.dto.UsersDTO;
import com.ak.entity.UsersEntity;
import com.ak.exception.InvalidCredentialsException;
import com.ak.exception.UserNotFoundException;
import com.ak.repository.UserRepository;

@Service
public class UserServiceMgmtImpl implements IUserMgmtService {
	
	@Autowired
	private ModelMapper model;
	
	@Autowired
	private UserRepository userRepo;

	@Override
	public String userRegister(UsersDTO user) {
		
		UsersEntity entity = model.map(user, UsersEntity.class);
		int idv =userRepo.save(entity).getUserId();
		
		return user.getUserName()+ " is registered Successfully with id : "+idv;
	}

	public LoginResponsDto userLogin(LoginDTO user) {

	    UsersEntity entity = userRepo.findByUserEmail(user.getUserEmail())
	            .orElseThrow(() -> new UserNotFoundException("Email not found!!!"));

	    if (!entity.getUserStatus()) {
	        throw new InvalidCredentialsException("User temporarily banned!!");
	    }

	    if (!user.getUserPassword().equals(entity.getUserPassword())) {
	        throw new InvalidCredentialsException("Invalid Credentials!!");
	    }

//	    // ✅ Correct mapping: Entity -> Response DTO
//	    LoginResponseDto userData = model.map(entity, LoginResponseDto.class);
	    LoginResponsDto userData = model.map(entity, LoginResponsDto.class);

	    return userData;
	}
	

}

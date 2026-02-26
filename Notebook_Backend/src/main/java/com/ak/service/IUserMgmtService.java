package com.ak.service;

import com.ak.dto.LoginDTO;
import com.ak.dto.LoginResponsDto;
import com.ak.dto.UsersDTO;
import com.ak.entity.UsersEntity;

public interface IUserMgmtService {
 
	public String userRegister(UsersDTO user);
	public LoginResponsDto userLogin(LoginDTO user);
}

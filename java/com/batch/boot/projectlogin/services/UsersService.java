package com.batch.boot.projectlogin.services;

import com.batch.boot.projectlogin.dto.UsersDTO;

public interface UsersService {
	public boolean authenticate(UsersDTO dto);
	public boolean registerUser(UsersDTO dto);
}

package com.batch.boot.projectlogin.services;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.batch.boot.projectlogin.dao.UsersDAO;
import com.batch.boot.projectlogin.dto.UsersDTO;
import com.batch.boot.projectlogin.entity.Users;
@Service
public class UsersServiceImpl implements UsersService {
	
	@Autowired
	UsersDAO usersDAO;
	
	public UsersServiceImpl() {
		super();
	}

	@Override
	public boolean authenticate(UsersDTO dto) {
		Users objUsers = new Users();
		BeanUtils.copyProperties(dto, objUsers);
		return usersDAO.authenticate(objUsers);
	}

	@Override
	public boolean registerUser(UsersDTO dto) {
		Users objUsers = new Users();
		BeanUtils.copyProperties(dto, objUsers);
		
		return usersDAO.registerUser(objUsers);
	}

}

package com.batch.boot.projectlogin.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.batch.boot.projectlogin.entity.Users;
import com.batch.boot.projectlogin.repository.UsersRepository;
@Component
public class UsersDAOImpl implements UsersDAO {
	
	@Autowired
	UsersRepository usersRepository;
	
	@Override
	public boolean authenticate(Users objUser) {
		Optional<Users> opUsers = usersRepository.findById(objUser.getUserName());
		if(opUsers.isPresent()) {
			Users dbUsers = opUsers.get();
			if(objUser.getPassword().equals(dbUsers.getPassword())) {
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean registerUser(Users objUser) {
		if(usersRepository.save(objUser)!=null) {
			return true;
		}
		return false;
	}

}

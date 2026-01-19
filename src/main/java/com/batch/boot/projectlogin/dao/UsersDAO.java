package com.batch.boot.projectlogin.dao;

import com.batch.boot.projectlogin.entity.Users;

public interface UsersDAO {
	public boolean authenticate(Users objUser);
	public boolean registerUser(Users objUser);
}

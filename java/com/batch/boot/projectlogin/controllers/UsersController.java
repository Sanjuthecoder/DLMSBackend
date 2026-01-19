package com.batch.boot.projectlogin.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.batch.boot.projectlogin.dto.UsersDTO;
import com.batch.boot.projectlogin.services.UsersService;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UsersController {
	@Autowired
	UsersService usersService;
	
	@PostMapping("/authenticate")
	public boolean controllerAuthenticate(@RequestBody UsersDTO dto) {
	    // Spring now extracts 'userName' and 'password' from the JSON body
	    return usersService.authenticate(dto);
	}
	@PostMapping("/newUser")
	public boolean controllerRegisterUser(@RequestBody UsersDTO dto) {
		return usersService.registerUser(dto);
	}
}

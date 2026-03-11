package com.movie.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movie.entity.VerifyAccount;
import com.movie.repository.VerifyAccRepo;

@Service
public class VerifyService 
{
	
	@Autowired
	private VerifyAccRepo verifyAccRepo;

	public String verifyUser(String username, String password) {

		VerifyAccount user=verifyAccRepo.findByUsername(username);

		if (user == null) {
			return "USER NOT FOUND";
		}

		if (!user.getPassword().equals(password)) {
			return "INVALID PASSWORD";
		}

		if (user.getRole().equals("ADMIN")||user.getRole().equals("admin")) {
			return "ADMIN";
		}

		if (user.getRole().equals("USER") ||user.getRole().equals("user")) {
			return "USER";
		}

		return "UNKNOWN ROLE";
	}
}

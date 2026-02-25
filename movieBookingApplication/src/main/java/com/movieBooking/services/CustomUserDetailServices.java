package com.movieBooking.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.movieBooking.repositary.UserRepositary;

@Service
public class CustomUserDetailServices implements UserDetailsService{
		  @Autowired
          private UserRepositary userrepositary;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		 
		return userrepositary.findByUsername(username)
				.orElseThrow(()-> new RuntimeException("username not found"));
	}

	
}

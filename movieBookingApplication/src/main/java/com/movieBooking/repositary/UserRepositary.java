package com.movieBooking.repositary;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import com.movieBooking.entities.Users;

public interface UserRepositary extends JpaRepository<Users, Long>{

	Optional<Users> findByUsername(String username);
	

}

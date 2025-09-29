package com.ecommerce.auth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ecommerce.auth.model.UserPrinciple;
import com.ecommerce.auth.model.Users;
import com.ecommerce.auth.repository.UserRepository;


@Service
public class MyUserDetailsService implements UserDetailsService {
	@Autowired
	private UserRepository repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		Users user = repo.findByUsername(username);
		if(user == null)
		{
			System.out.println("User not found");
			throw new UsernameNotFoundException("user not found");
			
		}
		return new UserPrinciple(user);
	}
}

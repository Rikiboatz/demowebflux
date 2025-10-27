package com.example.demowebflux.service.impl;

import com.example.demowebflux.dto.CreateUserRequest;
import com.example.demowebflux.exception.CustomErrorException;
import com.example.demowebflux.model.User;
import com.example.demowebflux.repository.UserRepository;
import com.example.demowebflux.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository userRepository;

    @Override
	public Mono<ResponseEntity<User>> createUser(CreateUserRequest request) {
		return this.existsByName(request.getName()).flatMap(exists -> {
			if (!exists) {
				User user = User.builder().name(request.getName()).email(request.getEmail()).build();
				return userRepository.save(user).map(ResponseEntity::ok);
			} else {
				return Mono.error(new CustomErrorException("User is duplicated."));
			}
		});
	}

	@Override
	public Mono<User> getUserByName(String name) {
		return userRepository.findByName(name)
				.switchIfEmpty(Mono.error(new RuntimeException("User not found.")));
	}

	private Mono<Boolean> existsByName(String name) {
		return userRepository.findByName(name).hasElement();
	}
}

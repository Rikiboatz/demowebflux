package com.example.demowebflux.service;

import com.example.demowebflux.dto.CreateUserRequest;
import com.example.demowebflux.model.User;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;

public interface UserService {

	Mono<ResponseEntity<User>> createUser(CreateUserRequest request);
	Mono<User> getUserByName(String name);
}

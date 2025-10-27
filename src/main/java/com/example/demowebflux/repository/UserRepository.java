package com.example.demowebflux.repository;

import com.example.demowebflux.model.User;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

public interface UserRepository extends R2dbcRepository<User, Long> {

	Mono<User> findByName(String name);
	Mono<User> findByEmail(String email);
}

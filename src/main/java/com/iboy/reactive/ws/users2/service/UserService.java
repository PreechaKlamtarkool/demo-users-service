package com.iboy.reactive.ws.users2.service;

import com.iboy.reactive.ws.users2.presentation.model.CreateUserRequest;
import com.iboy.reactive.ws.users2.presentation.model.UserRest;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface UserService extends ReactiveUserDetailsService {
    Mono<UserRest> createUser(Mono<CreateUserRequest> createUserRequestMono);
    Mono<UserRest> getUserById(UUID userId);
    Flux<UserRest> findAll(int page, int limit);
}

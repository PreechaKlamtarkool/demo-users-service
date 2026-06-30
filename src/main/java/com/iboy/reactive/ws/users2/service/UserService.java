package com.iboy.reactive.ws.users2.service;

import com.iboy.reactive.ws.users2.presentation.CreateUserRequest;
import com.iboy.reactive.ws.users2.presentation.UserRest;
import reactor.core.publisher.Mono;

public interface UserService {
    Mono<UserRest> createUser(Mono<CreateUserRequest> createUserRequestMono);
}

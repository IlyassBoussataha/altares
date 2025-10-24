package com.alt.auth.api.controller;

import com.alt.auth.api.mapper.UserDtoMapper;
import com.alt.auth.api.model.UserDto;
import com.alt.auth.business.service.IAuthService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController implements IAuthController {

    private final IAuthService authService;

    private final UserDtoMapper userDtoMapper;

    public AuthController(IAuthService authService, UserDtoMapper userDtoMapper) {
        this.authService = authService;
        this.userDtoMapper = userDtoMapper;
    }

    @Override
    public String createAccount(UserDto userDto) {
        return this.authService.createUser(this.userDtoMapper.mapToUser(userDto));
    }
}

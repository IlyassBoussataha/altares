package com.alt.auth.api.controller;

import com.alt.auth.api.model.UserDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public interface IAuthController {

    @Operation(summary = "Get a token", description = "Registers a new user account in the system and returns the token.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Account created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid input", content = @Content)
    })
    @PostMapping("/getToken")
    String createAccount(
        @Parameter(description = "User details for account creation", required = true, content = @Content(schema = @Schema(implementation = UserDto.class)))
        @RequestBody UserDto userDto
    );
}

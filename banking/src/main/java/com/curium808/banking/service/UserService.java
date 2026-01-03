package com.curium808.banking.service;

import com.curium808.banking.dto.AuthenticationRequest;
import com.curium808.banking.dto.AuthenticationResponse;
import com.curium808.banking.dto.UserDto;

public interface UserService extends AbstractService<UserDto> {

    Integer validateAccount(Integer id);

    Integer invalidateAccount(Integer id);

    //AuthenticationResponse register(UserDto userDto);

    //AuthenticationResponse authentificate(AuthenticationRequest request);
}

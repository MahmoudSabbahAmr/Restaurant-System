package com.spring.restaurentt.Service;

import com.spring.restaurentt.Model.DTO.UserDto;
import com.spring.restaurentt.Model.requestandresponse.LoginRequest;
import com.spring.restaurentt.Model.requestandresponse.SignUpRequest;
import com.spring.restaurentt.Model.requestandresponse.TokenResponse;
import com.spring.restaurentt.controller.vm.UserVm;

public interface UserService {
    void register(UserVm userVm);
    void registerUser(UserDto userDto);

    TokenResponse login(LoginRequest request);
//    void deleteAccount(String username);
//    void logout(String token);

}

package com.spring.restaurentt.Service.serviceimpl;

import com.spring.restaurentt.Configration.JwtTokenUtil;
import com.spring.restaurentt.Exception.SystemException;
import com.spring.restaurentt.Mapper.UserMapper;
import com.spring.restaurentt.Model.DTO.RoleDto;
import com.spring.restaurentt.Model.DTO.UserDetailsDto;
import com.spring.restaurentt.Model.DTO.UserDto;
import com.spring.restaurentt.Model.entity.RoleEntity;
import com.spring.restaurentt.Model.entity.UserDetails;
import com.spring.restaurentt.Model.entity.UserEntity;
import com.spring.restaurentt.Model.requestandresponse.LoginRequest;
import com.spring.restaurentt.Model.requestandresponse.SignUpRequest;
import com.spring.restaurentt.Model.requestandresponse.TokenResponse;
import com.spring.restaurentt.Repo.RoleRepo;
import com.spring.restaurentt.Repo.UserRepo;
import com.spring.restaurentt.Service.UserService;
import com.spring.restaurentt.controller.vm.UserVm;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.management.relation.Role;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor

public class UserServiceImpl  implements UserService {

    @Autowired
    private UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenUtil jwtTokenUtil;
    @Autowired
    private RoleRepo roleRepo;
    @Autowired
    private UserMapper userMapper;

    // registerManger
    @Override
    public void register(UserVm userVm) {
        if (userVm.getId() != null ||
                userVm.getUserDetailsDto().getId() != null) {
            throw new SystemException("please.id.must.be.null", HttpStatus.BAD_REQUEST);
        }
        if (userVm.getRolesDto() != null) {
            for (RoleDto roleDto : userVm.getRolesDto()) {
                if (roleDto.getRole_id() != null) {
                    throw new SystemException("role.id.must.be.null", HttpStatus.BAD_REQUEST);
                }
            }
        }
        if (userRepo.findByUsername(userVm.getUsername()).isPresent()) {
            throw new SystemException("username.exists", HttpStatus.BAD_REQUEST);

        }
        UserEntity userEntity = userMapper.toUserEntity(userVm);

        String Password = userVm.getPassword();
        userEntity.setPassword(passwordEncoder.encode(Password));

        List<RoleEntity> rolesList = userVm.getRolesDto().stream()
                .map(RoleDto::getCode)
                .map(roleName -> roleRepo.findByCode(roleName)
                        .orElseThrow(() -> new SystemException("role.not.found", HttpStatus.NOT_FOUND)))
                .collect(Collectors.toList());
        userEntity.setRoles(rolesList);
        UserDetails userDetails = new UserDetails();
        userDetails.setAge(userVm.getUserDetailsDto().getAge());
        userDetails.setPhoneNumber(userVm.getUserDetailsDto().getPhoneNumber());
        userDetails.setAddress(userVm.getUserDetailsDto().getAddress());
        userDetails.setUser(userEntity);
        userEntity.setUserDetails(userDetails);
        userRepo.save(userEntity);


    }

    @Override
    public void registerUser(UserDto userDto) {
        if (userDto.getId() != null ||
                userDto.getUserDetailsDto().getId() != null) {
            throw new SystemException("please.id.must.be.null", HttpStatus.BAD_REQUEST);
        }

        if (userRepo.findByUsername(userDto.getUsername()).isPresent()) {
            throw new SystemException("username.exists", HttpStatus.BAD_REQUEST);

        }
        UserEntity userEntity = userMapper.toUserEntity(userDto);

        String Password = userDto.getPassword();
        RoleEntity userRole = roleRepo.findByCode("USER").orElseThrow(
                () -> new SystemException("role.not.found", HttpStatus.NOT_FOUND)
        );
        userEntity.setPassword(passwordEncoder.encode(Password));
        userEntity.setRoles(List.of(userRole));
        UserDetails userDetails = new UserDetails();
        userDetails.setAge(userDto.getUserDetailsDto().getAge());
        userDetails.setPhoneNumber(userDto.getUserDetailsDto().getPhoneNumber());
        userDetails.setAddress(userDto.getUserDetailsDto().getAddress());
        userDetails.setUser(userEntity);
        userEntity.setUserDetails(userDetails);
        userRepo.save(userEntity);


    }

    @Override
    public TokenResponse login(LoginRequest request) {
        UserEntity user = userRepo.findByUsername(request.getUsername())
                .orElseThrow(() -> new SystemException("error.user.notFound", HttpStatus.NOT_FOUND));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new SystemException("error.credentials.invalid", HttpStatus.UNAUTHORIZED);
        }
        String token = jwtTokenUtil.generateToken(user);
        return new TokenResponse(token);
    }


}

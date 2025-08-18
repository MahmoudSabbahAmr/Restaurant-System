package com.spring.restaurentt.Configration;

import com.spring.restaurentt.Exception.SystemException;
import com.spring.restaurentt.Mapper.UserMapper;
import com.spring.restaurentt.Model.entity.UserEntity;
import com.spring.restaurentt.Repo.UserRepo;
import com.spring.restaurentt.controller.vm.UserVm;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepo userRepo;

    @Autowired
    private UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.info("username {}", username);
        Optional<UserVm> user = this.userRepo.findByUsername(username).map(userEntity -> userMapper.toUserVm(userEntity));
        user.orElseThrow(() -> new SystemException("error.userr.notFound", HttpStatus.NOT_FOUND));


        String password = user.get().getPassword();
        //log.info("password {}", password);
        String role = user.get().getRolesDto().toString();


        List<GrantedAuthority> roles = new ArrayList<>();
        roles.add(new SimpleGrantedAuthority("ROLE_" + role.toUpperCase()));
        log.info("roles {}", roles);

        return new CustomUserDetails(username, password, roles);
    }

}

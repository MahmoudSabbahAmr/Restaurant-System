//package com.spring.restaurentt.Service.serviceimpl;
//
//import com.spring.restaurentt.Model.entity.UserEntity;
//import com.spring.restaurentt.Model.requestandresponse.LoginRequest;
//import com.spring.restaurentt.Model.requestandresponse.SignUpRequest;
//import com.spring.restaurentt.Model.requestandresponse.TokenResponse;
//import com.spring.restaurentt.Repo.UserRepo;
//import com.spring.restaurentt.Service.UserService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//
//@Service
//public class UserServiceImpl  implements UserService {
//
//
//    @Autowired
//    private UserRepo userRepo;
//
//    @Override
//    public void register(SignUpRequest request) {
//        if (userRepo.existsByLogin(request.getLogin())) {
//            throw new RuntimeException("Login already exists"); // يُفضل لاحقًا ترجمته برسالة
//        }
//
//        UserEntity user = new UserEntity();
//        user.setLogin(request.getLogin());
//        user.setPassword(passwordEncoder.encode(request.getPassword()));
//        user.setActivated(true); // لو عندك حقل التفعيل
//        userRepo.save(user);
//    }
//
//    @Override
//    public TokenResponse login(LoginRequest request) {
//        var authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        request.getLogin(), request.getPassword()
//                )
//        );
//
//        String token = tokenProvider.createToken(authentication);
//        return new TokenResponse(token);
//    }
//}

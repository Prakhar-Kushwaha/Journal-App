package com.zoody.journal.Controller;

import com.zoody.journal.Model.User;
import com.zoody.journal.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpCookie;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;


import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthenticationManager authService;
    @Autowired
    private PasswordEncoder encode;
    @Autowired
    private UserRepo userRepo;

//    @Transactional
//    @PostMapping("/login")
//    public ResponseEntity<HttpCookie> auth(@RequestBody AuthService authRuqest){
//        Optional<User> user = userRepo.findByUsername(authRuqest.getUsername());
//        if(user.isPresent()){
//            String encodedPass = user.get().getPassword();
//            if(encode.matches(authRuqest.getPass(),encodedPass)){
//                return new ResponseEntity<>(HttpStatus.ACCEPTED);
//            }else {
//                throw new BadCredentialsException("Invalid Password");
//            }
//        }
//        else {
//            throw new UsernameNotFoundException("UserName Not FOUND");
//        }
//    }
    //No need to do this , becuase without auth , it will not allow


    @PutMapping("/delete")
    public ResponseEntity<HttpStatus> updateUser(Authentication authen){

        if(authen != null && authen.getPrincipal() instanceof UserDetails )
        {
            String username = authen.getName();
            Optional<User> user = userRepo.findByUsername(username);
            userRepo.delete(user.get());
            return ResponseEntity.ok(HttpStatus.ACCEPTED);
        }
        else
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }
}

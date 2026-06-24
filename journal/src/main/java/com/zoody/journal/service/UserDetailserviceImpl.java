package com.zoody.journal.service;


import com.zoody.journal.Model.User;
import com.zoody.journal.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;


import java.util.Optional;


@Component
public class UserDetailserviceImpl implements UserDetailsService {


   @Autowired
   UserRepo repo ;
   @Autowired
    PasswordEncoder pass;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> user = repo.findByUsername(username);
        if(user.isPresent()){
            UserDetails userDetails = org.springframework.security.core.userdetails.User.builder()
                    .username(user.get().getUsername())
                    .password(user.get().getPassword())//Gives Hashed Password, internally , spring does
//                    passwordEncoder.matches(enteredPassword, storedHashedPassword);
                    .roles(user.get().getRoles().toArray(String[]::new))
                    .build();
            return userDetails;
        }
        throw new UsernameNotFoundException("User NOT found "+ username);
    }
}

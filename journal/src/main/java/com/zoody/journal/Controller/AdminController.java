package com.zoody.journal.Controller;


import com.zoody.journal.Model.User;
import com.zoody.journal.Repository.UserRepo;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserRepo repo;

    @GetMapping()
    public List<User> getAllUsers(Authentication auth){
        return repo.findAll();
    }



}

package com.zoody.journal.Controller;

import com.zoody.journal.Model.User;
import com.zoody.journal.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/")
public class HomeController {


    @Autowired
    UserRepo ser;
    @GetMapping
    public String greet(){
        return "Welcome to Our HomePage";
    }

    //Public
    @PostMapping
    public ResponseEntity<HttpStatus> createUser(@RequestBody User j)  {
        return ResponseEntity.ok(HttpStatus.CREATED);
    }


}

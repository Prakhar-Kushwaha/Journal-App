package com.zoody.journal.Controller;

import com.zoody.journal.Model.User;
import com.zoody.journal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService ser;


    //Admin Control
//    @GetMapping
//    public ResponseEntity<List<User>> getUser(){
//        return ResponseEntity.ok(ser.getAllUser());
//    }


    //Public , so anyone can search
    @GetMapping("/{username}")
    public ResponseEntity<User> getUserByTitle(@PathVariable("username") String username){
        return ResponseEntity.ok(ser.getUserByUsername(username));
    }


    @PutMapping
    public boolean updateUser(@RequestBody User j, Authentication auth){
        return ser.updateUser(j);
    }


    /** Admin Has this authority **/
//    @DeleteMapping
//    public ResponseEntity<User> deleteUser(@RequestBody User id){
//        return ser.deleteUser(id.getId());
//    }
}

package com.jp.SpringSecEx.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jp.SpringSecEx.model.Users;
import com.jp.SpringSecEx.service.UserService;

@RestController
public class UserController {
  
  private final UserService service;

 UserController(UserService service) {
  this.service = service;
 }


@PostMapping("/register")
public Users registerUser(@RequestBody Users user){
  return service.registerUser(user);
}

@PostMapping("/login")
public String loginUser( @RequestBody Users user){
  return service.verify(user); 
}

}

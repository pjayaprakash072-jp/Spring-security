package com.jp.SpringSecEx.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.jp.SpringSecEx.model.Users;
import com.jp.SpringSecEx.repo.UserRepo;

@Service
public class UserService {


  private final UserRepo repo;

  UserService(UserRepo repo) {
    this.repo = repo;
  }

  private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

  public Users registerUser(Users user) {
    user.setPassword(encoder.encode(user.getPassword()));
    return repo.save(user);  
  }
  
}

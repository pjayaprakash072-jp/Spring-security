package com.jp.SpringSecEx.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.jp.SpringSecEx.model.UserPrincipal;
import com.jp.SpringSecEx.model.Users;
import com.jp.SpringSecEx.repo.UserRepo;

@Service
public class MyUserDetailsService implements UserDetailsService {

  private final UserRepo repo;

  MyUserDetailsService(UserRepo repo) {
    this.repo = repo;
  }
  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

    System.out.println("User name"+ username);
    Users user = repo.findByUsername(username);
    if( user == null){
      System.out.println("User Not Found");
      throw new UsernameNotFoundException("User Not Found!");
    }
    return new UserPrincipal(user);
  }
  
}

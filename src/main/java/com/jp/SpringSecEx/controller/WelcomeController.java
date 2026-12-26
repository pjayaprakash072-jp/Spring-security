package com.jp.SpringSecEx.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class WelcomeController {
  

  @GetMapping("/")
  public String home( HttpServletRequest request){  // COMMUNICATION WITH INNER HTTPSERVLET LAYER.
    return "Welcome to Spring Security Exmaple Project! \nWight session Id: "+ request.getSession().getId();
  }
}

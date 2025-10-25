package com.example.service;
import com.example.mapper.UserMapper;
import com.example.model.User;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.crypto.password.PasswordEncoder;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;
import java.util.Optional;

@Service
@Validated
public class UserService {

  private final UserMapper mapper;
  private final PasswordEncoder passwordEncoder;
  private final List<String> allowed = List.of("HR","IT","Finance","Sales","Operations","Marketing");

  public UserService(UserMapper mapper, PasswordEncoder passwordEncoder){
    this.mapper = mapper;
    this.passwordEncoder = passwordEncoder;
  }

  public List<User> getAll(){ return mapper.selectAll(); }

  public User findByEmail(String email) {
    return mapper.findByEmail(email).orElse(null);
  }

  public User findById(Long id) {
    return mapper.findById(id).orElse(null);
  }

  public void create(@Valid User user){
    if(!allowed.contains(user.getDepartment())){
      throw new IllegalArgumentException("Invalid department");
    }
    mapper.findByEmail(user.getEmail()).ifPresent(u->{throw new IllegalArgumentException("Email exists");});
    
    // Encode password before saving
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    
    // Set default role if not provided
    if (user.getRole() == null || user.getRole().isEmpty()) {
      user.setRole("USER");
    }
    
    mapper.insert(user);
  }

  public void update(@Valid User user){
    if(!allowed.contains(user.getDepartment())){
      throw new IllegalArgumentException("Invalid department");
    }
    
    // If password is being updated, encode it
    if (user.getPassword() != null && !user.getPassword().isEmpty()) {
      user.setPassword(passwordEncoder.encode(user.getPassword()));
    }
    
    mapper.update(user);
  }

  public void delete(Long id){ mapper.delete(id); }
}
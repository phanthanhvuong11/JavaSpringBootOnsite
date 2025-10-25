package com.example.controller;
import com.example.model.User;
import com.example.service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {
  private final UserService service;
  public UserController(UserService service){this.service=service;}

  @GetMapping
  public List<User> list(){ return service.getAll(); }

  @PostMapping
  public void create(@RequestBody User user){ service.create(user); }

  @PutMapping("/{id}")
  public void update(@PathVariable Long id,@RequestBody User user){
    user.setId(id);
    service.update(user);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id){ service.delete(id); }
}
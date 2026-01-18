package com.sumit.mybatis.controller;



import com.sumit.mybatis.entity.User;
import com.sumit.mybatis.service.UserService;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/users")
public class UserController {


private final UserService userService;


public UserController(UserService userService) {
this.userService = userService;
}


@PostMapping
public User create(@RequestBody User user) {
return userService.create(user);
}


@GetMapping("/{id}")
public User getById(@PathVariable Long id) {
return userService.getById(id);
}


@GetMapping
public List<User> getAll() {
return userService.getAll();
}


@PutMapping
public User update(@RequestBody User user) {
return userService.update(user);
}


@DeleteMapping("/{id}")
public String delete(@PathVariable Long id) {
userService.delete(id);
return "Deleted successfully";
}
}
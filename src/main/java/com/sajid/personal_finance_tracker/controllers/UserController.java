package com.sajid.personal_finance_tracker.controllers;
import com.sajid.personal_finance_tracker.modal.UserEntity;
import com.sajid.personal_finance_tracker.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class UserController {

    @Autowired
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("user/users")
    public ResponseEntity<List<UserEntity>> getUsers(){
        return ResponseEntity.ok(userService.getUsers());
    }

    @PostMapping("public/user")
    public ResponseEntity<UserEntity> createUser(@RequestBody UserEntity body){
        UserEntity savedUser = userService.createUser(body);
        return ResponseEntity.ok(body);
    }

    @PutMapping("user/{id}")
    public ResponseEntity<UserEntity> updateUser(@PathVariable String id, @RequestBody UserEntity body){
       UserEntity savedUser = userService.updateUser(id, body);
       return  ResponseEntity.ok(savedUser);
    }

    @DeleteMapping("user/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable String id){
        userService.deleteUser(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}

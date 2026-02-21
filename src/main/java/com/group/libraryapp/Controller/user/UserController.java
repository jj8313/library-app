package com.group.libraryapp.Controller.user;

import com.group.libraryapp.dto.User.request.UserCreateRequest;
import com.group.libraryapp.dto.User.request.UserUpdateRequest;
import com.group.libraryapp.dto.User.response.UserResponse;
import com.group.libraryapp.service.user.UserServiceV1;
import com.group.libraryapp.service.user.UserServiceV2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

      private final UserServiceV2 userService;

      @Autowired
    public UserController(UserServiceV2 userService){
        this.userService = userService;
    }
    @PostMapping("/user")
    public void saveUser(@RequestBody UserCreateRequest ucr){
        userService.saveUser(ucr);
    }

    @GetMapping("/user")
    public List<UserResponse> getUsers() {
       return userService.getUsers();
    }
    @PutMapping("/user")
    public void updateUser(@RequestBody UserUpdateRequest udr){
        userService.updateUser(udr);
    }

    @DeleteMapping("/user")
    public void deleteUser(@RequestParam String name){
       userService.deleteUser(name);
    }
    @GetMapping("/user/error")
    public void errorTest(){
        throw new IllegalArgumentException();
    }
}

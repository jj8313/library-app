package com.group.libraryapp.service.user;

import com.group.libraryapp.domain.user.User;
import com.group.libraryapp.dto.User.request.UserCreateRequest;
import com.group.libraryapp.dto.User.request.UserUpdateRequest;
import com.group.libraryapp.dto.User.response.UserResponse;
import com.group.libraryapp.repository.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceV2 {

    private  final UserRepository userRepository;

    public UserServiceV2(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    // 아래 함수가 잘될때 start transcion
   @Transactional
    public void saveUser(UserCreateRequest request)  {
        User u = userRepository.save(new User(request.getName(), request.getAge()));

    }
    @Transactional(readOnly = true)
    public List<UserResponse> getUsers(){
     List<User> users= userRepository.findAll();
     return users.stream().map(
             user -> new UserResponse(user.getId(),user.getName(),user.getAge())).collect(Collectors.toList());

    }
    @Transactional
    public void updateUser(UserUpdateRequest request){
     User user=  userRepository.findById(request.getId())
                .orElseThrow(IllegalArgumentException::new);

     user.updateName(request.getName());
     userRepository.save(user);
    }
    @Transactional
    public  void deleteUser(String name){
        //조회
        User user = userRepository.findByName(name)
                .orElseThrow(IllegalArgumentException::new);

        if(user == null){
            throw new IllegalArgumentException();
        }
        userRepository.delete(user);
    }
}

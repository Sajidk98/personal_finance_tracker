package com.sajid.personal_finance_tracker.services;

import com.sajid.personal_finance_tracker.modal.UserEntity;
import com.sajid.personal_finance_tracker.repositories.UserRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<UserEntity> getUsers(){
       return userRepository.findAll();
    }

    public UserEntity createUser(UserEntity user){
        return userRepository.save(user);
    }

    public UserEntity updateUser(String id, UserEntity body) {
        return userRepository.findById(id)
                .map(user->{
                    user.setName(body.getName());
                    user.setAge(body.getAge());
                    return userRepository.save(user);
                })
                .orElseThrow(()->new UsernameNotFoundException("User not found"));
    }

    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }
}

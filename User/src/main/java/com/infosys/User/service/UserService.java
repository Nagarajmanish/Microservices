package com.infosys.User.service;

import com.infosys.User.repository.UserRepository;
import com.infosys.User.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

//    @Autowired
//    private UserRepository userRepository;


    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public Optional<User> getUserId(Long id){
        return userRepository.findById(id);
    }

    public User createUser(User user)
    {
        return userRepository.save(user);
    }

}

package com.SpringBootJobApp.Spring.Boot.Job.APP.service;

import com.SpringBootJobApp.Spring.Boot.Job.APP.model.User;
import com.SpringBootJobApp.Spring.Boot.Job.APP.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    private BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

    public User saveUser(User user) {
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        System.out.println(user.getPassword());
        return  userRepo.save(user);
    }
}

package com.SpringBootJobApp.Spring.Boot.Job.APP.service;

import com.SpringBootJobApp.Spring.Boot.Job.APP.model.User;
import com.SpringBootJobApp.Spring.Boot.Job.APP.repo.UserPrincipal;
import com.SpringBootJobApp.Spring.Boot.Job.APP.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByUsername(username);
        // User object will have username, password and id
        if (user == null) {
            throw new UsernameNotFoundException(username);
        }
        return new UserPrincipal(user);
    }
}

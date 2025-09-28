package com.SpringBootJobApp.Spring.Boot.Job.APP.repo;

import com.SpringBootJobApp.Spring.Boot.Job.APP.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {

    User findByUsername(String username);

}

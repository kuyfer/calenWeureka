package com.calendarco.userservice;

import com.calendarco.userservice.entities.Role;
import com.calendarco.userservice.entities.User;
import com.calendarco.userservice.services.UserService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class UserServiceApplication {
    @Autowired
    UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }
    @Bean
    BCryptPasswordEncoder bCryptPasswordEncoder() {return new BCryptPasswordEncoder();}
    @PostConstruct
    void initializeUsers(){
        userService.addRole(new Role(null,"ADMIN"));
        userService.addRole(new Role(null,"USER"));

        userService.saveUser(new User(null,"admin","123",true,null));
        userService.saveUser(new User(null,"test","123",true,null));

        userService.addRoleToUser("admin","ADMIN");
        userService.addRoleToUser("test","USER");

    }
}

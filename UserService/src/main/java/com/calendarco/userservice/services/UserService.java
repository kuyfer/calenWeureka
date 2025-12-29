package com.calendarco.userservice.services;

import com.calendarco.userservice.entities.Role;
import com.calendarco.userservice.entities.User;

import java.util.List;

public interface UserService {
    User saveUser(User user);
    User findByUsername(String username);
    Role addRole(Role role);
    User addRoleToUser(String username,String role);
    List<User> findAllUsers();
}

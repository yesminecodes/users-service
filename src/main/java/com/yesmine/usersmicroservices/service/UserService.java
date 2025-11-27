package com.yesmine.usersmicroservices.service;

import com.yesmine.usersmicroservices.entities.Role;
import com.yesmine.usersmicroservices.entities.User;

import java.util.List;

public interface UserService {
    User saveUser(User user);
    User findUserByUsername (String username);
    Role addRole(Role role);
    User addRoleToUser(String username, String rolename);
    List<User> findAllUsers();
}

package com.yesmine.usersmicroservices.repos;

import com.yesmine.usersmicroservices.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}

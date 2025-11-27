package com.yesmine.usersmicroservices.repos;

import com.yesmine.usersmicroservices.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByRole(String role);
}

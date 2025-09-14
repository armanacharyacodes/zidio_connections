package com.zidio_connections.zidio_connections.repository;

import com.zidio_connections.zidio_connections.entity.User;
import com.zidio_connections.zidio_connections.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUserEmail(String email);
    Optional<User> findByUserName(String userName);

    List<User> findByRole(Role role);

    Long countByRole(Role role);

    Long countByRoleAndActive(Role role, Boolean active);
}

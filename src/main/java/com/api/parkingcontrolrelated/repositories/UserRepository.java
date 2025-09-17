package com.api.parkingcontrolrelated.repositories;

import com.api.parkingcontrolrelated.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;
import java.util.List;

public interface UserRepository extends JpaRepository<User, UUID> {
    List<User> findUsersByRolesId(UUID roleId);
    List<User> findUsersByUserName(String userName);
}

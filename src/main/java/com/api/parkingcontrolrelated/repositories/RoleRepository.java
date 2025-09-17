package com.api.parkingcontrolrelated.repositories;

import com.api.parkingcontrolrelated.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;
import java.util.List;

public interface RoleRepository extends JpaRepository<Role, UUID> {

    List<Role> findRolesByUsersId(UUID userId);
}

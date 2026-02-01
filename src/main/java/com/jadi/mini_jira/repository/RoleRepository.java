package com.jadi.mini_jira.repository;

import com.jadi.mini_jira.entity.Role;
import com.jadi.mini_jira.enums.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {

    Optional<Role> findByName(RoleName name);

    boolean existsByname(RoleName name);

    boolean existsByName(RoleName roleName);
}

package com.facem_bani_inc.coffee_shop_server.repository;

import com.facem_bani_inc.coffee_shop_server.entity.Role;
import com.facem_bani_inc.coffee_shop_server.model.enums.ERole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(ERole name);
}

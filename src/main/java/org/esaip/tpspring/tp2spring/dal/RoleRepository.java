package org.esaip.tpspring.tp2spring.dal;

import org.esaip.tpspring.tp2spring.bo.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role,Integer> {
}

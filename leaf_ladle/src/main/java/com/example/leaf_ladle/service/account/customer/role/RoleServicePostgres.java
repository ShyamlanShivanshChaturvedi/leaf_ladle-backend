package com.example.leaf_ladle.service.account.customer.role;

import com.example.leaf_ladle.entity.account.Role;
import com.example.leaf_ladle.repository.account.customer.CustomerRoleRepositoryPostgres;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import javax.management.relation.RoleNotFoundException;

@Service
@Primary
public class RoleServicePostgres implements RoleService {
    private final CustomerRoleRepositoryPostgres roleRepository;

    public RoleServicePostgres(CustomerRoleRepositoryPostgres roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public Role getRoleByName(String roleName) throws RoleNotFoundException {
        return roleRepository.getRoleByRoleName(roleName)
                .orElseThrow(() -> new RoleNotFoundException("Role Not Found!"));
    }
}

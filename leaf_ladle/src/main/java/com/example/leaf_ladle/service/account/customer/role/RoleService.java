package com.example.leaf_ladle.service.account.customer.role;

import com.example.leaf_ladle.entity.account.Role;

import javax.management.relation.RoleNotFoundException;


public interface RoleService {
    public Role getRoleByName(String roleName) throws RoleNotFoundException;
}

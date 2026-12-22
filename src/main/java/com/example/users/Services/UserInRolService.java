package com.example.users.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.users.entities.Role;
import com.example.users.entities.User;
import com.example.users.entities.UserInRol;
import com.example.users.repositories.RoleRepository;
import com.example.users.repositories.UserInRolRepository;
import com.example.users.repositories.UserRepository;

@Service
public class UserInRolService {

    @Autowired
    private UserInRolRepository userInRolRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    public UserInRol assignRole(Integer userId, Integer roleId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe el usuario " + userId));

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe el rol " + roleId));

        UserInRol userInRol = new UserInRol();
        userInRol.setUser(user);
        userInRol.setRole(role);
        return userInRolRepository.save(userInRol);
    }

    public List<UserInRol> getUserInRolsByRole(Integer roleId) {
        if (!roleRepository.existsById(roleId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "No existe el rol " + roleId);
        }

        return userInRolRepository.findByRoleId(roleId);
    }
}

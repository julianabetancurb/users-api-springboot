package com.example.users.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.users.Services.UserInRolService;
import com.example.users.entities.UserInRol;

@RestController
@RequestMapping
public class UserInRolController {

    @Autowired
    private UserInRolService service;

    @PostMapping("/users/{userId}/roles/{roleId}")
    public ResponseEntity<Void> assignRole(
            @PathVariable Integer userId,
            @PathVariable Integer roleId) {
        service.assignRole(userId, roleId);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/roles/{roleId}/users")
    public ResponseEntity<List<UserInRol>> getUserInRolsByRole(
            @PathVariable Integer roleId) {
        return ResponseEntity.ok(service.getUserInRolsByRole(roleId));
    }
}

package com.example.users.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.users.entities.User;
import com.example.users.entities.UserInRol;

@Repository
public interface UserInRolRepository extends JpaRepository<UserInRol, Integer> {

    @Query("select userInRol from UserInRol userInRol where userInRol.role.id = :roleId")
    List<UserInRol> findByRoleId(@Param("roleId") Integer roleId);

    List<UserInRol> findByUser(User user);
}

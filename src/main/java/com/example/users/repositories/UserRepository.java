package com.example.users.repositories;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.users.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    public Optional<User> findByUsername(String username);

    @Query("SELECT u FROM User u WHERE u.username = :username AND u.password = :password")
    public Optional<User> findByUsernameAndPassword(String username, String password);

    //esto NO es sql, es JPQL 
    @Query("SELECT u.username FROM User u")
    public List<String> findUsernames();

}

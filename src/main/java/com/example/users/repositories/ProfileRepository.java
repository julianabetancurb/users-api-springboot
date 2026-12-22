package com.example.users.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.users.entities.Profile;

@Repository
public interface ProfileRepository extends CrudRepository<Profile, Integer>{

    @Query("SELECT p FROM Profile p WHERE p.user.id=?1 AND p.user.id=?2")
    public Optional<Profile> findByUserIdAndProfileId(int userId, int profileId);


}

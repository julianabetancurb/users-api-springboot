package com.example.users.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.users.entities.Address;
 

@Repository
public interface AddressRepository extends CrudRepository<Address, Integer> {

    @Query("SELECT a from Address a where a.profile.user.id =?1 AND a.profile.id =?2 ")
    public List<Address> findByProfileId(int userId, int profileId);

}

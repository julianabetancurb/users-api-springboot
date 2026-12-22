package com.example.users.Services;

import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.users.entities.Address;
import com.example.users.entities.Profile;
import com.example.users.repositories.AddressRepository;
import com.example.users.repositories.ProfileRepository;


@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private ProfileRepository profileRepository;    

 

    public List<Address> findAddressesByProfileAndUserId(int userId,int profileId){
        return addressRepository.findByProfileId(userId, profileId);
    }



    public Address createAddress(Address address, int userId, int profileId) {
        
        Optional<Profile> response = profileRepository.findByUserIdAndProfileId(userId, profileId);

        if(response.isPresent()){

            address.setProfile(response.get());
            return addressRepository.save(address);

        }else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("profile %s not found", profileId));
        }

    


}
}
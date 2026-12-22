package com.example.users.Services;

import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.users.entities.Profile;
import com.example.users.entities.User;
import com.example.users.repositories.ProfileRepository;
import com.example.users.repositories.UserRepository;

@Service
public class ProfileService {

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private UserRepository userRepository;

    public Profile create( int userId, Profile profile){
       Optional<User> result = userRepository.findById(userId);
       if (result.isPresent()){
            profile.setUser(result.get());
            return profileRepository.save(profile);

       }else{
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("User %s no encontrado",userId));
       }}

       public Profile getByUserIdAndProfileId(Integer userId, Integer profileId){
        return profileRepository.findByUserIdAndProfileId(userId, profileId)
        .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("user %snot found", userId)));

    }
}

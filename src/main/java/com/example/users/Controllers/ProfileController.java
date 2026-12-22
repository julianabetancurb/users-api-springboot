package com.example.users.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.users.Services.ProfileService;
import com.example.users.entities.Profile;

@RestController
@RequestMapping("/users/{userId}/profiles")
public class ProfileController {

    @Autowired
    private ProfileService service; 

    @PostMapping
    public ResponseEntity<Profile> create( @PathVariable("userId") int userId, @RequestBody Profile profile){
        return new ResponseEntity<Profile>(service.create(userId, profile), HttpStatus.CREATED);


    }

    @GetMapping("/{profileId}")
    public ResponseEntity<Profile> getById(@PathVariable("userId") int userId,@PathVariable("profileId") int profileId){
        return new ResponseEntity<Profile>(service.getByUserIdAndProfileId(userId,profileId), HttpStatus.OK);

    }


}

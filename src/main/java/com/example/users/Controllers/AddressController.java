package com.example.users.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.users.Services.AddressService;
import com.example.users.entities.Address;

import io.micrometer.core.ipc.http.HttpSender.Response;

@RestController
@RequestMapping("/users/{userId}/profiles/{profileId}/addresses")
public class AddressController {

    @Autowired
    private AddressService service;

    @GetMapping
    public ResponseEntity<List<Address>> findAdressesByProfileAndUserId(@PathVariable("userId") int userId,
            @PathVariable("profileId") int profileId) {
        return new ResponseEntity<List<Address>>(service.findAddressesByProfileAndUserId(userId, profileId),
                HttpStatus.OK);

    }

    @PostMapping
    public ResponseEntity<Address> create(@RequestBody Address address, 
        @PathVariable("userId") int userId,
        @PathVariable("profileId") int profileId
    )
    {
        return new ResponseEntity<Address>(service.createAddress(address,userId,profileId), HttpStatus.CREATED);
    }

}

package com.example.users;

import java.util.Random;
import org.slf4j.Logger;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.users.config.JulsUserDetailsService;
import com.example.users.entities.Role;
import com.example.users.entities.User;
import com.example.users.entities.UserInRol;
import com.example.users.repositories.RoleRepository;
import com.example.users.repositories.UserInRolRepository;
import com.example.users.repositories.UserRepository;
import com.github.javafaker.Faker;

@SpringBootApplication
public class UsersApplication implements ApplicationRunner{


	@Autowired
	private Faker faker;

	@Autowired
	private UserRepository repository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private UserInRolRepository userInRoleRepository;

	@Autowired
	private JulsUserDetailsService userDetailsService;

	public static final Logger log = LoggerFactory.getLogger(UsersApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(UsersApplication.class, args);
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		Role roles[] = {new Role("ADMIN"), new Role("SUPPORT"),
		 new Role("USER")};

		for(Role role : roles){
			roleRepository.save(role);
		}

		User admin = new User();
		admin.setUsername("admin");
		admin.setPassword("password");
		User createdAdmin = repository.save(admin);
		userInRoleRepository.save(new UserInRol(createdAdmin, roles[0]));

		for(int i = 0; i< 30; i++) {
			User user = new User();
			user.setUsername(faker.name().username() + "_" + i);
			user.setPassword(faker.dragonBall().character());
			

			User created = repository.save(user);

			UserInRol userInRol = new UserInRol(created, roles[new Random().nextInt(3)]);
			userInRoleRepository.save(userInRol);
		}

		for (User user : repository.findAll()) {
			UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
			log.info("Usuario: {}, contraseña: {}, roles: {}",
					userDetails.getUsername(), user.getPassword(), userDetails.getAuthorities());
		}
	}

}

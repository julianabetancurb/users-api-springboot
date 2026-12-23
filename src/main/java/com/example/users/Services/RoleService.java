package com.example.users.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.users.entities.Role;
import com.example.users.models.AuditDetails;
import com.example.users.repositories.RoleRepository;

import tools.jackson.databind.ObjectMapper;

@Service
public class RoleService {

    @Autowired
    private RoleRepository repository;
    @Autowired
    private KafkaTemplate<Integer, String> kafkaTemplate;

    private ObjectMapper mapper = new ObjectMapper();

    public List<Role> getRoles() {
        return repository.findAll();
    }

    public Role createRole(Role role) {

        Role rolecreated = repository.save(role);
        AuditDetails details= new AuditDetails(SecurityContextHolder.getContext().getAuthentication().getName(), role.getName());
        
        kafkaTemplate.send("devs4j-topic", mapper.writeValueAsString(details));

        return rolecreated;
    }

    public Role updateRole(Integer roleId, Role role) {

        Optional<Role> result = repository.findById(roleId);

        if (result.isPresent()) {
            return repository.save(role);

        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    String.format("El role con id $d no existe", roleId));
        }
    }

    public void deleteRole(Integer roleId) {
        Optional<Role> result = repository.findById(roleId);

        if (result.isPresent()) {
            repository.delete(result.get());
            ;

        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    String.format("El role con id %s no existe", roleId));
        }
    }

}

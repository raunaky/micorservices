package com.in28minutes.rest.webservices.restfulwebservices.user;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
public class UserResource {

    private UserDaoService daoService;

    public UserResource(UserDaoService daoService) {
        this.daoService = daoService;
    }

    //GET /users
    @GetMapping("/users")
    public List<User> retrieveAllUsers() {
        return daoService.findAll();
    }


    //Get /users/{id}
    @GetMapping("/users/{id}")
    public User retrieveUser(@PathVariable Integer id)  {
        System.out.println(id);
        User user =  daoService.findUser(id);

        if(user == null) {
            throw new UserNotFoundException("id :"+ id);
        }
        return user;
    }

//    /POST /users

    @PostMapping("/users")
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        User savedUser = daoService.saveUser(user);
        // /users/4 => /users /{id} , user.getId()
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedUser.getId())
                .toUri();
        //location /users/4 - uri

        return ResponseEntity.created(location).build();
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Integer id) {
        System.out.println("user id to be deleted: " + id);
        daoService.deleteById(id);
    }

}

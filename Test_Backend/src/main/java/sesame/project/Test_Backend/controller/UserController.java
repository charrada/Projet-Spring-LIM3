package sesame.project.Test_Backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sesame.project.Test_Backend.entity.UserEntity;
import sesame.project.Test_Backend.service.UserServiceInter;

import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("user")
public class UserController {

@Autowired
UserServiceInter userServiceInter;

        //  CREATE
        @PostMapping("/add")
        public UserEntity createUser(@RequestBody UserEntity user) {
            return userServiceInter.createUser(user);
        }

        // All
        @GetMapping("/getAll")
        public List<UserEntity> getAllUsers() {
            return userServiceInter.getAllUsers();
        }

    @PostMapping("/login")
    public UserEntity login(@RequestBody UserEntity user) {
        return userServiceInter.login(user.getEmail(), user.getPassword());
    }


    @GetMapping("get/{id}")
    public UserEntity getUserById(@PathVariable Long id) {
        return userServiceInter.getUserById(id);
    }

        //  UPDATE
        @PutMapping("update/{id}")
        public UserEntity updateUser(@PathVariable Long id, @RequestBody UserEntity user) {
            return userServiceInter.updateUser(id, user);
        }

        //  DELETE
        @DeleteMapping("delete/{id}")
        public void deleteUser(@PathVariable Long id) {
            userServiceInter.deleteUser(id);
        }



}

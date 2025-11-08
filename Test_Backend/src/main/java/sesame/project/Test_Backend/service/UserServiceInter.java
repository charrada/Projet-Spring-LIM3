package sesame.project.Test_Backend.service;

import sesame.project.Test_Backend.entity.UserEntity;

import java.util.List;

public interface UserServiceInter {



    UserEntity createUser(UserEntity user);

    List<UserEntity> getAllUsers();


    UserEntity updateUser(Long id, UserEntity user);

    void deleteUser(Long id);

    UserEntity getUserById(Long id);

    UserEntity login(String email, String password);
}

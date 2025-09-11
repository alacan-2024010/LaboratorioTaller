package com.alanlacan.Ejercicio2.service;

import com.alanlacan.Ejercicio2.model.User;

import java.util.List;

public interface UserService {

    List<User> getAllUsers();//Lista de todos los usuarios
    User getUserById(Integer id);//Busca un usuario por el id
    User saveUser(User user);//Agrega un nuevo usuario
    User updateUser(Integer id, User user);//actualiza un usuario
    void deleteUser(Integer id);//eliminar un usuario por medio del id

}

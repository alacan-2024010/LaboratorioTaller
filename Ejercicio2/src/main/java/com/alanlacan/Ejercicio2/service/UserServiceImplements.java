package com.alanlacan.Ejercicio2.service;


import com.alanlacan.Ejercicio2.model.User;
import com.alanlacan.Ejercicio2.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.converter.json.GsonBuilderUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImplements implements UserService{

    private final UserRepository userRepository;
    private final Validacion validacion;

    public UserServiceImplements(UserRepository userRepository, Validacion validacion) {
        this.userRepository = userRepository;
        this.validacion = validacion;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public User saveUser(User user) {
        String mensaje = validacion.validarUsuario(user);
        if (mensaje != null) {
            throw new DataIntegrityViolationException(mensaje);
        }

        return userRepository.save(user);
    }

    @Override
    public User updateUser(Integer id, User user) {
        User existinUser = userRepository.findById(id).orElse(null);
            if (existinUser !=null){
                existinUser.setFirstName(user.getFirstName());
                existinUser.setLastName(user.getLastName());
                existinUser.setEmail(user.getEmail());

                String mensaje = validacion.validarUsuario(existinUser);
                if (mensaje != null) {
                    throw new DataIntegrityViolationException(mensaje);
                }
                return userRepository.save(existinUser);
            }

        return null;
    }

    @Override
    public void deleteUser(Integer id) {
        userRepository.deleteById(id);

    }
}

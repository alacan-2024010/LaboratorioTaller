package com.alanlacan.Ejercicio2.service;

import com.alanlacan.Ejercicio2.model.User;
import org.springframework.stereotype.Component;
import com.alanlacan.Ejercicio2.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

@Component
public class Validacion{

    private static UserRepository userRepository;

    @Autowired
    public Validacion(UserRepository userRepository) {
        Validacion.userRepository = userRepository;
    }

    public String validarUsuario(User user) {
        //Lista de correos permitidos
        List<String> correosPermitidos = new ArrayList<>();
        correosPermitidos.add("gmail.com");
        correosPermitidos.add("outlook.com");
        correosPermitidos.add("hotmail.com");
        correosPermitidos.add("kinal.edu.gt");
        correosPermitidos.add("yahoo.com");

        if (userRepository.existsByFirstNameAndLastName(user.getFirstName(), user.getLastName())) {
            return "El nombre: "+ user.getFirstName() +" o el apellido: " + user.getLastName() + " ya existe en la base de datos";
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            return "El correo electrónico " + user.getEmail() + " ya esta usado en la base de datos";
        }


        //Validar los dominios de los correos
        String email = user.getEmail();
        String dominio = email.substring(email.indexOf("@") + 1);
        if (!correosPermitidos.contains(dominio.toLowerCase())) {
            return "El dominio del correo electrónico no está permitido. Solo se aceptan: " + correosPermitidos;
        }

        return null;
    }

    public String deleteUser(Integer id){
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return "El usuario con ID " + id + " ha sido eliminado correctamente";
        } else {
            return "No se encontró un usuario con ID " + id;
        }

    }

}

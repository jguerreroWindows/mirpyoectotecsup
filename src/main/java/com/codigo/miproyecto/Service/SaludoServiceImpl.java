package com.codigo.miproyecto.Service;


import org.springframework.stereotype.Service;

@Service
public class SaludoServiceImpl {

    public String getSaludo(){
        return "Hola Spring Boot, desde la service";
    }

}

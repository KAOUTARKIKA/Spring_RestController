package com.tp.spring_restcontroller;

import com.tp.spring_restcontroller.entities.Compte;
import com.tp.spring_restcontroller.entities.TypeCompte;
import com.tp.spring_restcontroller.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class SpringRestControllerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringRestControllerApplication.class, args);
    }
}
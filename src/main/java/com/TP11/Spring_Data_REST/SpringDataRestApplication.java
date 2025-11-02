package com.TP11.Spring_Data_REST;

import com.TP11.Spring_Data_REST.entities.Client;
import com.TP11.Spring_Data_REST.entities.Compte;
import com.TP11.Spring_Data_REST.entities.TypeCompte;
import com.TP11.Spring_Data_REST.repositories.ClientRepository;
import com.TP11.Spring_Data_REST.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import java.util.Date;

@SpringBootApplication
public class SpringDataRestApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringDataRestApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository,
                            ClientRepository clientRepository,
                            RepositoryRestConfiguration restConfiguration) {
        return args -> {
            restConfiguration.exposeIdsFor(Compte.class, Client.class);

            Client client1 = clientRepository.save(new Client(null, "Client 1", "client1@email.com"));
            Client client2 = clientRepository.save(new Client(null, "Client 2", "client2@email.com"));

            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, client1));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT, client1));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, client2));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT, client2));

            // Affichage des comptes créés
            compteRepository.findAll().forEach(c -> {
                System.out.println(c.toString());
            });

            // Affichage des clients créés
            clientRepository.findAll().forEach(cl -> {
                System.out.println(cl.toString());
            });
        };
    }
}
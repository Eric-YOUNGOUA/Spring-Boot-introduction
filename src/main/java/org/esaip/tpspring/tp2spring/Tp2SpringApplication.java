package org.esaip.tpspring.tp2spring;

import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
import org.esaip.tpspring.tp2spring.bo.Animal;
import org.esaip.tpspring.tp2spring.bo.Species;
import org.esaip.tpspring.tp2spring.dal.AnimalRepository;
import org.esaip.tpspring.tp2spring.dal.PersonRepository;
import org.esaip.tpspring.tp2spring.dal.RoleRepository;
import org.esaip.tpspring.tp2spring.dal.SpeciesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.awt.*;
import java.util.HashSet;
import java.util.Set;

@SpringBootApplication
public class Tp2SpringApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Tp2SpringApplication.class, args);
    }
    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private SpeciesRepository speciesRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private AnimalRepository animalRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        /*System.out.println("\n\n\nAfficher la liste de toutes les personnes \n\n");
        personRepository.findAll().forEach(System.out::println);

        System.out.println("\n\n\nAjouter des éléments dans la base de donnée\n\n");
        Species species = new Species("Tortue","Chélonien");
        speciesRepository.save(species);

        System.out.println("\n\n\nRechercher un élément par son id\n\n");
        System.out.println(roleRepository.findById(1));

        System.out.println("\n\n\nSupprimer une entité avec delete\n\n");
        animalRepository.deleteById(3);*/

        System.out.println("\n\n\n");
        //personRepository.findAllThoseWhoHaveThisAnimal("Max").forEach(System.out::println);
        System.out.println(animalRepository.countAllBySex("M"));

    }
}

package org.esaip.tpspring.tp2spring.dal;

import org.esaip.tpspring.tp2spring.bo.Animal;
import org.esaip.tpspring.tp2spring.bo.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface PersonRepository extends JpaRepository<Person,Integer> {
    Set<Person> findByLastNameOrFirstName(String lastName, String firstName);
    Set<Person>findAllByAgeGreaterThan(int age);
    @Query("select p from Person p where p.age>=:ageStart and p.age<=:ageEnd")
    Set<Person>findAllByAgeBetween(int ageStart, int ageEnd);
    @Query("select distinct p from Person p join p.animals a where a.name=:name")
    Set<Person>findAllThoseWhoHaveThisAnimal(String name);
}

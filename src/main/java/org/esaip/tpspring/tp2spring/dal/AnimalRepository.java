package org.esaip.tpspring.tp2spring.dal;

import org.esaip.tpspring.tp2spring.bo.Animal;
import org.esaip.tpspring.tp2spring.bo.Species;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.awt.*;
import java.util.List;
import java.util.Set;

@Repository
public interface AnimalRepository extends JpaRepository<Animal,Integer> {
    Set<Animal> findAllBySpecies_CommonName(String speciesCommonName);
    Set<Animal> findAllByColorIn(Set<String> colors);
    @Query("select count(a) from Animal a where a.sex=:sex")
    int countAllBySex(String sex);
}

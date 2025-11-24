package org.esaip.tpspring.tp2spring.dal;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.esaip.tpspring.tp2spring.bo.Species;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface SpeciesRepository extends JpaRepository<Species,Integer> {
    Set<Species> findFirstByCommonName(String commonName);
    Set<Species> findAllByLatinNameContainingIgnoreCase(String latinName);
    @Query("select s from Species s order by s.commonName asc ")
    Set<Species> findAllSortedByCommonNameAsc();
    @Query("select s from Species s where s.commonName=:commonName")
    Set<Species> findAllByCommonNameLike(String commonName);


}

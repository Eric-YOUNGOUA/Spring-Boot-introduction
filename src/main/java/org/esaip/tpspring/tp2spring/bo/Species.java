package org.esaip.tpspring.tp2spring.bo;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "species")
public class Species {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "common_name")
    private String commonName;
    @Column(name = "latin_name")
    private String latinName;
    @OneToMany(mappedBy = "species", // Le nom de l'attribut dans la classe Emprunt qui a le @ManyToOne
            cascade = CascadeType.ALL, // Optionnel : pour cascader les opérations (persist, remove)
            fetch = FetchType.LAZY // Optionnel : chargement différé par défaut, meilleur pour la performance
    )
    private Set<Animal> animals;

    public Species() {}

    public Species(String common_name,String latinName) {
        this.commonName = common_name;
        this.latinName = latinName;
    }

    public int getId() {
        return id;
    }

    public String getCommonName() {
        return commonName;
    }

    public void setCommonName(String commonName) {
        this.commonName = commonName;
    }

    public String getLatinName() {
        return latinName;
    }

    public void setLatinName(String latinName) {
        this.latinName = latinName;
    }

    @Override
    public String toString() {
        return "Species{" +
                "id=" + getId() +
                ", common_name='" + getCommonName() + '\'' +
                ", latin_name='" + getLatinName() + '\'' +
                '}';
    }
}

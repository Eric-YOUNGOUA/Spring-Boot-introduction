package org.esaip.tpspring.tp2spring.bo;

import jakarta.persistence.*;

import java.util.Objects;
import java.util.Set;

@Entity
@Table(name="animal")
public class Animal {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name="color")
    private String color;
    @Column(name = "name")
    private String name;
    @Column(name = "sex")
    private String sex;
    @ManyToOne(fetch = FetchType.LAZY,
            cascade = CascadeType.PERSIST
    )
    @JoinColumn(name = "species_id", nullable = false)
    private Species species;
    @ManyToMany(mappedBy = "animals",cascade = CascadeType.PERSIST)
    private Set<Person> people;

    public Animal() {}

    public Animal(String color, String name, String sex, Species species) {
        this.color = color;
        this.name = name;
        if (Objects.equals(sex, "M") || Objects.equals(sex, "F")){
            this.sex = sex;
        }else {
            this.sex=null;
        }
        this.species = species;
    }

    public int getId() {
        return id;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        if (Objects.equals(sex, "M") || Objects.equals(sex, "F")){
            this.sex = sex;
        }else {
            this.sex=null;
        }
    }

    public Species getSpecies() {
        return species;
    }

    public void setSpecies(Species species) {
        this.species = species;
    }

    public Set<Person> getPeople() {
        return people;
    }

    public void setPeople(Set<Person> people) {
        this.people = people;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "id=" + getId() +
                ", color='" + getColor() + '\'' +
                ", name='" + getName() + '\'' +
                ", sex='" + getSex() + '\'' +
                '}';
    }
}

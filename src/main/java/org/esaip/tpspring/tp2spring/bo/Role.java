package org.esaip.tpspring.tp2spring.bo;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "role")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int  id;
    @Column(name = "label")
    private String label;
    @ManyToMany(mappedBy = "roles",cascade = CascadeType.PERSIST)
    private Set<Person> people;

    public Role() {}

    public Role(String label) {
        this.label = label;
    }

    public int getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Set<Person> getPeople() {
        return people;
    }

    public void setPeople(Set<Person> people) {
        this.people = people;
    }

    @Override
    public String toString() {
        return "Role{" +
                "id=" + getId() +
                ", label='" + getLabel() + '\'' +
                '}';
    }
}

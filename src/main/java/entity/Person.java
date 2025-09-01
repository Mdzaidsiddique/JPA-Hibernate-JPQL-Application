package entity;

import jakarta.persistence.*;

@Entity
@NamedNativeQuery(
        name = "Person.deletePersonByID",
        query = "delete from Person p where p.id = ?"
)
@NamedQuery(
        name = "Person.findAllPerson",
        query = "Select p from Person p"
)
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String name;
    private String surname;

    public Person(){

    }

    // getter
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getSurname() {
        return surname;
    }
    // setter


    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    @Override
    public String toString() {
        return "id: "+id+ ", name: "+name+", surname: "+surname;
    }
}

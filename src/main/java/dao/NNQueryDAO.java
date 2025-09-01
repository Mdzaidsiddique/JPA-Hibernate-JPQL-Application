package dao;

import entity.Person;

import java.util.List;

public interface NNQueryDAO {

    // normal jpa query
    public abstract void savePersoon(Person p);

    // named query - jpql
    public abstract List<Person> getPersonList();

    // native query - sql
    public abstract  List<String> getPersonByID(int pId);

    // named native query
    public abstract void deletePublicByID(int id);
}

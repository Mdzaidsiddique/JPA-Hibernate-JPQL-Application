package dao;

import entity.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import utility.NNQueryUtil;

import java.util.List;

public class NNQueryDaoImpl implements NNQueryDAO{

    // normal JPA
    @Override
    public void savePersoon(Person p) {

        try{
            EntityManager em = NNQueryUtil.getEMF().createEntityManager();
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            em.persist(p);
            tx.commit();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // named query - jpql
    @Override
    public List<Person> getPersonList(){
        EntityManager em = NNQueryUtil.getEMF().createEntityManager();

        return em
                .createNamedQuery("Person.findAllPerson", Person.class)
                .getResultList();
    }

    // native query - sql
    @Override
    public List<String> getPersonByID(int pId){
        EntityManager em = NNQueryUtil.getEMF().createEntityManager();

        Query query = em.createNativeQuery("select p.name from Person p where p.id = "+pId);

        List<String> pNames = query.getResultList();
        return pNames;
    }

    @Override
    public void deletePublicByID(int id){
        EntityManager em = NNQueryUtil.getEMF().createEntityManager();

        em.getTransaction().begin();

        Query query = em.createNamedQuery("Person.deletePersonByID");
        query.setParameter(1,id).executeUpdate();

        em.getTransaction().commit();
        System.out.println("public record deleted");
    }



}

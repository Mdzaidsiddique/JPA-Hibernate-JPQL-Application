import dao.NNQueryDAO;
import dao.NNQueryDaoImpl;
import entity.Person;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        NNQueryDAO nd = new NNQueryDaoImpl();

        Person p = new Person();
        p.setName("md zaid al");
        p.setSurname("alif sidd");

//        nd.savePersoon(p);

        List<Person> pl = nd.getPersonList();
        for (Person p2 : pl){
            System.out.println(p2);
        }

        System.out.println(pl);

        List<String> pNames= nd.getPersonByID(2);
        System.out.println(pNames);

//        nd.deletePublicByID(152);
    }
}

package utility;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class NNQueryUtil {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("named-native-jpa-persistence-unit");

    public static EntityManagerFactory getEMF(){
        return emf;
    }

}

package model.util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityManagerUtil {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("PezzeriaPU");

    public static EntityManagerFactory getEmf(){
        return emf;
    }

    public static void close(){
        if(emf.isOpen()) emf.close();
    }
}

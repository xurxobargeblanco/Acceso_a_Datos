import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("NOMBRE_UNIDAD");
             EntityManager em = emf.createEntityManager()) {

            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                Cliente c1 = new Cliente("Xurxo");
                Cliente c2 = new Cliente("Lucas", LocalDate.of(1995,3,23));
        //        em.persist(c1);
                em.persist(c2);
                tx.commit();
            } catch (Exception e) {
                if (tx.isActive()) tx.rollback();
                System.out.println("Error : " + e.getCause());
            }
        }
    }
}

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.slf4j.bridge.SLF4JBridgeHandler;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        SLF4JBridgeHandler.removeHandlersForRootLogger();
        SLF4JBridgeHandler.install();
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
             EntityManager em = emf.createEntityManager()) {
             EntityTransaction et = em.getTransaction();
            try {
                et.begin();
                Cliente cliente = new Cliente("Nigga", LocalDate.of(2006, 11, 6));
                Cliente cliente2 = new Cliente("Diddy",LocalDate.of(1990,8,12));
                em.persist(cliente);
                em.persist(cliente2);
                et.commit();
            } catch (Exception e) {
                if (et.isActive()) et.rollback();
                e.printStackTrace();
            }
        }
    }
}

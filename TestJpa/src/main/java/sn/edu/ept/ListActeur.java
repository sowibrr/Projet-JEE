package sn.edu.ept;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import sn.edu.ept.entites.Actor;

import java.util.List;

public class ListActeur {
    static void main() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("GestionPU");
        EntityManager em = emf.createEntityManager();

        TypedQuery<Actor> query = em.createQuery("select a from Actor a order by a.actorId", Actor.class);
        List<Actor> acteurs = query.getResultList();

        System.out.println("Liste des acteurs :");
        for (Actor a : acteurs) {
            System.out.println(a.getActorId() + " - " + a.getFirstName() + " " + a.getLastName());
        }
        System.out.println("Nombre d'acteurs : " + acteurs.size());

        em.close();
        emf.close();
    }
}

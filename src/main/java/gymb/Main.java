package gymb;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

    public static void main(String[] args){

      EntityManagerFactory emf = Persistence.createEntityManagerFactory("gymb");
      var repository = new WorkoutClassRepository(emf);

       try( var em = emf.createEntityManager();){

//           Instructor instructor = new Instructor("Anders Svensson", "079-487 35 32");
//           em.getTransaction().begin();
//           em.persist(instructor);
//           em.getTransaction().commit();








       } finally {
           emf.close();
       }


    }
}

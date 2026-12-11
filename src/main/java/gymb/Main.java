package gymb;



import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalTime;

public class Main {

    public static void main(String[] args){

      EntityManagerFactory emf = Persistence.createEntityManagerFactory("gymb");
      var repository = new WorkoutClassRepository(emf);

       repository.createInstructor("Sven Tumba", "070-295 45 98");
       repository.createWorkOut("Zumba","WEDNESDAY", LocalTime.of(12,00), 20 );

C
}

}


//       try( var em = emf.createEntityManager();){
//
//       } finally {
//           emf.close();
//       }
//
//
//    }

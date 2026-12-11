package gymb;



import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalTime;

public class Main {

    public void main() {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("gymb");

        try {
            var repository = new WorkoutClassRepository(emf);




//            repository.createInstructor("Sven Tumba", "070-295 45 98");
//            repository.createWorkOut("Zumba", "MONDAY", LocalTime.of(18, 0), 20);
//            repository.upDateWorkOut(3,"Aerobics", "SUNDAY", LocalTime.of(15,30),15, 2);
//             repository.findById(2);
//                repository.findAll();
//            repository.findByWeekday("THURSDAY");

            repository.deleteById(5);




        } finally {
            emf.close();
        }
    }
}
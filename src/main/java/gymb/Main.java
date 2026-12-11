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
//            repository.upDateWorkOut(1,"Aerobics", "SUNDAY", LocalTime.of(14,30),15);
//              repository.findById(2);
//                repository.findAll();
//            repository.findByWeekday("MONDAY");

            repository.deleteById(15);




        } finally {
            emf.close();
        }
    }
}
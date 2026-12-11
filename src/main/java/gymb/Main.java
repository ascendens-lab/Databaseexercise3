package gymb;



import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalTime;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("gymb");

        try {
            var repository = new WorkoutClassRepository(emf);

            repository.createInstructor("Sven Tumba", "070-295 45 98");
            repository.createWorkOut("Zumba", "WEDNESDAY",
                    LocalTime.of(12, 0), 20);

        } finally {
            emf.close();
        }
    }
}
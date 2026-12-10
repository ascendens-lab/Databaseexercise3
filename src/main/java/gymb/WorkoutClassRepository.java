package gymb;

import jakarta.persistence.EntityManagerFactory;

public class WorkoutClassRepository {

    private final EntityManagerFactory emf;

    public WorkoutClassRepository(EntityManagerFactory emf){
        this.emf = emf;
    }


}

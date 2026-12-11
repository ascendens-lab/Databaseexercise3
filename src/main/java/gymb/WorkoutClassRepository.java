package gymb;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalTime;


public class WorkoutClassRepository {
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("gymb");

    public WorkoutClassRepository(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void createInstructor(String n, String p) {
        try (var em = emf.createEntityManager()) {

            try {
                Instructor instructor = new Instructor(n, p);
                em.getTransaction().begin();
                em.persist(instructor);
                em.getTransaction().commit();
            } catch (Exception e) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw e;
            }
        }
    }

    public void createWorkOut(String workoutname, String weekday, LocalTime startTime, Integer maxSpots, Integer instrutorId) {
        try (var em = emf.createEntityManager()) {

            try {var workout = new WorkoutClass(workoutname, weekday, startTime, maxSpots, instrutorId);
                em.getTransaction().begin();
                em.persist(workout);
                em.getTransaction().commit();
            } catch (Exception e) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw e;
            }
        }
    }

    public void upDateWorkOut(Integer id, String workoutname, String weekday,
                              LocalTime startTime, Integer maxSpots, Integer instructor_id) {
        try (var em = emf.createEntityManager()) {
            try {
                var workout = em.find(WorkoutClass.class, id);

                em.getTransaction().begin();
                workout.setWorkout(workoutname);
                workout.setWeekday(weekday);
                workout.setStartTime(startTime);
                workout.setMaxSpots(maxSpots);

                var instructor = em.find(Instructor.class, instructor_id);
                workout.setInstructor(instructor);

                em.getTransaction().commit();
            } catch (Exception e) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw e;
            }
        }
    }

        public void findById(Integer id) {
            try (var em = emf.createEntityManager()) {
                try {
                    var found = em.find(WorkoutClass.class, id);

                    IO.print(found.getMaxSpots() + ": " + found.getWorkout());

                } catch (Exception e) {
                    if (em.getTransaction().isActive()) {
                        em.getTransaction().rollback();
                    }
                    throw e;
                }
            }
        }

            public void findAll() {
                    try (var em = emf.createEntityManager()) {
                        var found = em.createQuery("SELECT w FROM WorkoutClass w", WorkoutClass.class)
                                .getResultList();

                        for (WorkoutClass workout : found) {
                           IO.print(workout.getWorkout() + ", ");
                            IO.print(workout.getWeekday() + ", ");
                            IO.print(workout.getStartTime() + ", ");
                            IO.print(workout.getMaxSpots() + ", \n");
                        }

                    }
                }
                public void  findByWeekday(String weekday) {
                    try (var em = emf.createEntityManager()) {
                        try {
                            var found = em.createQuery("SELECT w FROM WorkoutClass w WHERE w.weekday = :day",
                                            WorkoutClass.class)
                                    .setParameter("day", weekday)
                                    .getResultList();

                            for (WorkoutClass workout : found) {
                                IO.println( workout.getWeekday() + ": " +workout.getWorkout()+ ", " +workout.getStartTime()
                                        );
                            }

                        } catch (Exception e) {
                            if (em.getTransaction().isActive()) {
                                em.getTransaction().rollback();
                            }
                            throw e;
                        }
                    }
                }

    public void deleteById(Integer id) {
        try (var em = emf.createEntityManager()) {
            try {
                var found = em.find(WorkoutClass.class, id);

                em.getTransaction().begin();
                em.remove(found);
                em.getTransaction().commit();


            } catch (Exception e) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw e;
            }
        }
    }



}






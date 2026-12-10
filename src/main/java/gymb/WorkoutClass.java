package gymb;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "workout_class")
public class WorkoutClass {


    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;
}


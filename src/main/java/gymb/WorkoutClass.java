package gymb;

import jakarta.persistence.*;

import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "workout_class")
public class WorkoutClass {


    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column(name = "workout_class_id")
    private Integer id;

    @Column(name = "work_out_name")
    private String workOut;

    @Column (name = "weekday")
    private String weekday;

    @Column (name = "start_time")
    private LocalTime startTime;

    @Column(name ="max_spots")
    private Integer maxSpots;

       public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public WorkoutClass() {
    }

    public WorkoutClass( String workOut, String weekday, LocalTime startTime, Integer maxSpots, Integer instrutorId){
        this.workOut= workOut;
        this.weekday = weekday;
        this.startTime = startTime;
        this.maxSpots = maxSpots;

    }


     public Integer getMaxSpots() {
        return maxSpots;
    }

    public void setMaxSpots(Integer maxSpots) {
        this.maxSpots = maxSpots;
    }

    public String getWorkout() {
        return workOut;
    }

    public void setWorkout(String workout) {
        this.workOut = workout;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public String getWeekday() {
        return weekday;
    }

    public void setWeekday(String weekday) {
        this.weekday = weekday;
    }




    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;
}




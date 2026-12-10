package gymb;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "instructor")
public class Instructor {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String phone;

    @OneToMany(mappedBy = "instructor")
    private List<WorkoutClass> workoutClasses;

    public int getId() {
        return id;

    }
    public int setId (int id){
       return this.id = id;
    }

    public String getName(){
        return name;
    }

    public String setName(String name){
        return this.name = name;
    }

    public String getPhone(){
        return this.phone = phone;
    }

    public String setPhone(String phone){
        return this.phone = phone;
    }
}


package gymb;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "instructor")
public class Instructor {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column(name = "instructor_id")
    private Integer id;

    @Column(name= "instructor_name")
    private String name;

    @Column(name = "instructor_phone")
    private String phone;

    public Instructor() {
    }

    public Instructor(String name,String phone){
        this.name = name;
        this.phone = phone;
    }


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
        return phone;
    }

    public String setPhone(String phone){
        return this.phone = phone;
    }

}



# Inlämningsuppgift 3

#### 1.
drop database if exists gymb;
create database gymb;

create table instructor (
instructor_id int primary key auto_increment,
instructor_name varchar(255),
instructor_phone varchar(15)


);

create table workout_class(
workout_class_id int primary key auto_increment,
work_out_name varchar(255) not null,
weekday ENUM('MONDAY', 'TUESDAY', 'WEDNESDAY',
'THURSDAY', 'FRIDAY', 'SATURDAY', 'SUNDAY'),
start_time time not null,
max_spots int not null check ( workout_class.max_spots > 0 AND max_spots<=20 ),
instructor_id int,
foreign key ( instructor_id) references instructor(instructor_id)
);

### 2.
insert into instructor (instructor_name, instructor_phone)
values ('Annika Hansson' , '0704357654');

set @weekday = 'WEDNESDAY';
set @start_time = '10:00:00';
set @instructor_id = 2;
insert into workout_class (work_out_name, weekday, start_time, max_spots, instructor_id)

select 'Aerobics', @weekday, @start_time, 15,@instructor_id

where not exists(
select 1

    from workout_class
    where weekday = @weekday
    and start_time = @start_time
    and instructor_id = @instructor_id
    );

### 3.

select start_time, work_out_name
from  workout_class
where weekday = 'WEDNESDAY'
order by start_time;

![img_1.png](src/main/img_1.png)

select  work_out_name, workout_class.weekday, workout_class.start_time, instructor_name
from workout_class
join instructor on instructor.instructor_id = workout_class.instructor_id

![img_2.png](src/main/img_2.png)

select instructor_name, count(workout_class_id)
from workout_class
join instructor on instructor.instructor_id = workout_class.instructor_id
group by instructor_name;

![img_5.png](src/main/img_5.png)

select instructor_name, count(workout_class_id)
from instructor
left join workout_class on  workout_class.instructor_id =instructor.instructor_id
group by instructor_name
having count(workout_class_id) = 0;

![img_4.png](src/main/img_4.png)

## 4.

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

public WorkoutClass() {
}

    public WorkoutClass( String workOut, String weekday, LocalTime startTime, Integer maxSpots){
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



-- 5.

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

    public void createWorkOut(String workoutname, String weekday, LocalTime startTime, Integer maxSpots) {
        try (var em = emf.createEntityManager()) {

            try {var workout = new WorkoutClass(workoutname, weekday, startTime, maxSpots);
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

        public void upDateWorkOut(Integer id, String workoutname, String weekday, LocalTime startTime,Integer maxSpots) {
            try (var em = emf.createEntityManager()) {
                try {
                    var workout = em.find(WorkoutClass.class, id);

em.getTransaction().begin();
workout.setWorkout(workoutname);
workout.setWeekday(weekday);
workout.setStartTime(startTime);
workout.setMaxSpots(maxSpots);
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

IO.print(found.getMaxSpots() + found.getWorkout());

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

-- 6.

### create
![img.png](img.png)

repository.createInstructor("Sven Tumba", "070-295 45 98");

![img_1.png](img_1.png)

### update

![img_4.png](img_4.png)

repository.upDateWorkOut(3,"Aerobics", "SUNDAY", LocalTime.of(15,30),15, 2);

![img_5.png](img_5.png)

###  findById

repository.findById(4);

![img_12.png](img_12.png)



### findAll


repository.findAll();

![img_8.png](img_8.png)

### findByWeekday

repository.findByWeekday("THURSDAY");

![img_9.png](img_9.png)

### deleteById

![img_10.png](img_10.png)

repository.deleteById(5);

![img_11.png](img_11.png)





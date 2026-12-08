-- 1.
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

-- 2.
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

-- 3.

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



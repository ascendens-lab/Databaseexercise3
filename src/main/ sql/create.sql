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



set @weekday = 'FRIDAY';
set @start_time = '17:00:00';
set @instructor_id = 3;

insert into workout_class (work_out_name, weekday, start_time, max_spots, instructor_id)

select 'Zumba', @weekday, @start_time, 15,@instructor_id

where not exists(
    select 1

    from workout_class
    where weekday = @weekday
    and start_time = @start_time
    and instructor_id = @instructor_id
    );






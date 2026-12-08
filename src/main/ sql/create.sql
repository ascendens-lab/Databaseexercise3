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
    start_time datetime not null,
    max_spots int not null check ( 0 <=max_spots<=20 ),
    instructor_id int,
    foreign key (max_spots) references  instructor (instructor_id),
    foreign key ( instructor_id) references instructor(instructor_id)
);



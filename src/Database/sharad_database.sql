create database sharad;
use sharad;

create table ss(
id int primary key auto_increment,
s_name varchar(50),
age int
);

alter table ss modify column id int after age;
select * from ss;

alter table ss modify column age int first;
select * from ss;
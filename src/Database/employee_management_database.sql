create database employee_management;
use employee_management;

create table login(userName varchar(50),password varchar(20));
select * from login;

insert into login values('admin','admin@123');

create table employee(name varchar(40),fname varchar(40),dop varchar(40),salary varchar(40),address varchar(40),phone varchar(40),email varchar(40),education varchar(40),post varchar(40),adhar varchar(40),empId varchar(40));
select * from employee;
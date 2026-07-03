create database money;
use money;

create table phone_shop(
id int primary key auto_increment,
p_name varchar(50),
phone_no long,
email varchar(20),
address varchar(20)
);

insert into phone_shop(p_name,phone_no,email,address) values
('shravani',5455555963,'mrudul@23','mumbai'),
('shravani',5455555963,'mrudul@23','mumbai'),
('shravani',5455555963,'mrudul@23','mumbai'),
('shravani',5455555963,'mrudul@23','mumbai');

select * from phone_shop;
drop database money;

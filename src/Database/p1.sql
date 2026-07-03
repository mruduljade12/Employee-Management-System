use test;

create table customers(
customer_id int primary key auto_increment,
c_name varchar(50),
city varchar(50)
);

create table orders(
order_id int primary key,
customer_id int,
amount int,
foreign key(customer_id) references customers(customer_id)
);

insert into customers(c_name,city) values
('jhon','pune'),
('mrudul','chiplun');

insert into orders(order_id,customer_id,amount) values
(101,1,500),
(102,2,700);

select c_name from customers;
select c_name from customers where city = 'pune';
select * from orders where amount > 600;
select * from orders order by amount desc;
select count(customer_id) as count_of_customers from customers;
select avg(amount) as number_of_orders from orders;
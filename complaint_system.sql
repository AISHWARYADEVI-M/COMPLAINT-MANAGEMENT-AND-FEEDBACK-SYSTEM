create database complaint_system;
use complaint_system;
CREATE TABLE users (
user_id INT PRIMARY KEY auto_increment,
name VARCHAR(100) NOT NULL,
email VARCHAR(100) UNIQUE NOT NULL,
password VARCHAR(100) NOT NULL,
role VARCHAR(20) NOT NULL
);

CREATE TABLE complaints (
complaint_id INT PRIMARY KEY auto_increment,
user_id INT NOT NULL,
title VARCHAR(200),
category VARCHAR(100),
description TEXT,
status VARCHAR(50),
created_at TIMESTAMP DEFAULT current_timestamp,
foreign key (user_id) references users(user_id));

CREATE TABLE feedback(
feedback_id INT primary key auto_increment,
user_id INT NOT NULL,
message TEXT,
submitted_at timestamp default current_timestamp,
foreign key(user_id) references users(user_id) );

insert into users (name, email,password,role) 
values('ADMIN' , 'ADM@gmail.com' , 'ADMIN123' , 'ADMIN');
  SHOW TABLES;
  SELECT * FROM complaints;
  SELECT * FROM users;


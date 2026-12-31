create database airlinemanagementSystem;
use airlinemanagementSystem;
create table login(username varchar(20), password varchar(20));
insert into login values("admin","admin");
select * from login;
show tables;
create table passenger(name varchar(20),nationality varchar(20),phone varchar(15),address varchar(50),aadhar varchar(12),gender varchar(20));
show tables;
select * from passenger;
create table flight(f_code varchar(20),f_name varchar(20), source varchar(40),destination varchar(40));
describe flight; /*isse table creation k bata deta hai*/
insert into flight values("1001","AI-1212","Delhi","Mumabi");
insert into flight values("100","AI-1453","Delhi","Goa");
insert into flight values("1003","AI-1112","Mumabi","Cheanni");
insert into flight values("1004","AI-3222","Delhi","Amritsar");
insert into flight values("1005","AI-1211","Delhi","Ayodhya");
insert into flight values("1006","AI-1200","Kolkata","Mumabi");
insert into flight values("1007","AI-1451","Mumabi","Goa");
insert into flight values("1008","AI-1111","Mumabi","Punjab");
insert into flight values("1000","AI-3223","Kolkata","Amritsar");
insert into flight values("1009","AI-1234","Patna","Kolkata");
select * from flight;
create table reservation(PNR varchar(15), TICKET varchar(20), aadhar varchar(20),name varchar(20),
nationality varchar(30),flightname varchar(15),flightcode varchar(20),src varchar(30),
des varchar(30),ddate varchar(30));
describe reservation;
select * from reservation;

create table cancel(pnr varchar(20),name varchar(40),
cancelno varchar(20), fcode varchar(20), ddate varchar(30));

select * from reservation;
select * from cancel;
TRUNCATE TABLE passenger;
select * from passenger;


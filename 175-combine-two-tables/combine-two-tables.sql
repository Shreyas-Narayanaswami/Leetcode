# Write your MySQL query statement below

select firstName,lastName ,city ,state 
From Person LEFT join  Address 
on Person.personId= Address.personId;

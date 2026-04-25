create table IF NOT EXISTS my_employee
(
    name   varchar(255) null,
    id     int primary key AUTO_INCREMENT,
    salary int         not null
);


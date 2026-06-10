# HibernateEMS

A simple Employee Management System built with Hibernate, Servlets, and MySQL.


## What this project does

- Add new departments
- Add employees under specific departments
- View complete employee list
- Filter employees by department (Dept 30)



## Tech Stack

- Java (Servlets)
- Hibernate 5.6
- MySQL 8
- JSP/JSTL
- Tomcat 9
- Maven



## How to run

1. Import as Maven project in Eclipse
2. Update MySQL credentials in `hibernate.cfg.xml`
3. Create database: `CREATE DATABASE hibdb;`
4. Run on Tomcat 9
5. Access: `http://localhost:8080/HibernateEMS/`


## API Endpoints

| Function | URL |
|----------|-----|
| Add Department | `/addDepartment?deptName=X&location=Y` |
| Add Employee | `/addEmployee?empName=X&salary=Y&deptId=Z` |
| View All | `/viewAllEmployees` |
| Dept 30 Employees | `/dept30` |



## Known Issues

Nothing major. Just make sure MySQL is running before starting Tomcat.



## Why I built this

College project — wanted to understand how Hibernate works instead of plain JDBC. Also got to learn servlet mapping and JSP forwarding.



## Status

Working fine on local Tomcat 9. Need to add update/delete features later.

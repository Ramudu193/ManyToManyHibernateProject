# Many-To-Many Mapping using Hibernate (Spring Boot + JPA)

## 📌 Project Description

This project demonstrates Many-To-Many relationship mapping using Hibernate and Spring Boot JPA.

In this project, multiple records of one entity can be related to multiple records of another entity.
Many-To-Many mapping is commonly used in relational databases and this project shows how to implement it using JPA annotations.

This project is created for practicing Hibernate ORM and Spring Boot backend development.

---

## 🚀 Features

- Spring Boot application
- Hibernate ORM mapping
- Many-To-Many relationship
- JPA annotations
- MySQL database connection
- Automatic table creation
- Data persistence using Hibernate

---

## 🛠 Technologies Used

- Java
- Spring Boot
- Hibernate
- Spring Data JPA
- MySQL
- Maven

---

## 📂 Concept Used

Many-To-Many Mapping

Example:

- One Student → Many Courses
- One Course → Many Students

- One User → Many Roles
- One Role → Many Users

- One Author → Many Books
- One Book → Many Authors

---

## 📂 Example Mapping

### Entity 1

```java
@Entity
public class Student {

    @Id
    @GeneratedValue
    int id;

    String name;

    @ManyToMany
    List<Course> courses;

}
```

### Entity 2

```java
@Entity
public class Course {

    @Id
    @GeneratedValue
    int id;

    String courseName;

    @ManyToMany(mappedBy = "courses")
    List<Student> students;

}
```

---

## 📂 Project Structure

```
many-to-many-project/
│
├── entity/
│   ├── Student.java
│   ├── Course.java
│
├── repository/
│
├── controller/
│
├── application.properties
│
└── README.md
```

---

## ▶ How to Run

1. Open project in IDE

- Spring Tool Suite
- IntelliJ
- VS Code

2. Configure database

```
spring.datasource.url=jdbc:mysql://localhost:3306/dbname
spring.datasource.username=root
spring.datasource.password=****
spring.jpa.hibernate.ddl-auto=update
```

3. Run main class

```
SpringBootApplication.java
```

4. Test API using Postman / Browser

```
http://localhost:8080
```

---

## 🎯 Learning Purpose

- Understand Hibernate relationships
- Learn Many-To-Many mapping
- Learn JPA annotations
- Practice backend development
- Prepare for Java Backend interviews

---

## 👨‍💻 Author

Ramudu Gurrapu  
Java Full Stack Developer  
GitHub: https://github.com/Ramudu193  
Email: gurrapuramudu11@gmail.com

---

# CRUD Operating Using H2 in SpringBoot

This is a Spring Boot REST API project that demonstrates a many-to-many relationship between Student and Teacher without using @ManyToMany.

Instead of directly mapping Student and Teacher using @ManyToMany, this project uses a separate mapping entity called StudentTeacher.

## Requirement Covered

- In-memory database using H2
- Student CRUD APIs
- Get all teachers related to a student by student id
- Many-to-many relationship implemented without @ManyToMany
- Manual table creation using SQL DDL
- Hibernate table generation disabled
- SQL query logging enabled
- Production-style layered architecture

## Tech Stack

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 In-Memory Database
- Maven

## Database Design

The project uses three tables:

- student
- teacher
- student_teacher

## Relationship
Student 1 --- many StudentTeacher many --- 1 Teacher

This is implemented using:
- @OneToMany
- @ManyToOne
- FetchType.LAZY

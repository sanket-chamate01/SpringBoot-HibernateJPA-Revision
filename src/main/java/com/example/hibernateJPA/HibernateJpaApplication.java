package com.example.hibernateJPA;

import com.example.hibernateJPA.dao.StudentDAO;
import com.example.hibernateJPA.dao.StudentDAOImpl;
import com.example.hibernateJPA.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HibernateJpaApplication {

	// Entry point - starts Spring Boot application
	public static void main(String[] args) {
		SpringApplication.run(HibernateJpaApplication.class, args);
	}

    // CommandLineRunner executes after Spring context is loaded
    // Spring automatically injects StudentDAO implementation (finds StudentDAOImpl)
    @Bean
    public CommandLineRunner commandLineRunner(StudentDAO studentDAO) {
        return runner -> {
//            createStudent(studentDAO);
            createMultipleStudents(studentDAO);
//            System.out.println(studentDAO.findById(1));
//            readStudent(studentDAO);
//            listAllStudents(studentDAO);
//            orderStudentsBy(studentDAO, "firstName");
//            orderStudentsBy(studentDAO, "lastName");
//            updateStudent(studentDAO);
//            deleteStudentById(studentDAO);
//            deleteStudentByLastName(studentDAO, "Public");
        };
    }

    private void deleteStudentById(StudentDAO studentDAO) {
        int studentId = 2;
        System.out.println("Deleting Student with ID = " + studentId);
        studentDAO.delete(studentId);
        System.out.println("Listing remaining Students:");
        listAllStudents(studentDAO);
    }

    private void deleteStudentByLastName(StudentDAO studentDAO, String lastName){
        System.out.println("Deleting student with lastname as " + lastName + ".......");
        studentDAO.deleteByLastName(lastName);
        System.out.println("All Students.....");
        listAllStudents(studentDAO);
    }

    private void updateStudent(StudentDAO studentDAO){
        System.out.println("Updating student....");

        // retrieve student based on the id
        int studentId = 1;
        Student student = studentDAO.findById(studentId);

        // change first name to "Scooby"
        System.out.println("Updating student first name to 'Scooby'....");
        student.setFirstName("Scooby");

        // change last name to "Doo"
        System.out.println("Updating student last name to 'Doo'....");
        student.setLastName("Doo");

        // change email to "sco.doo@xyz.com"
        System.out.println("Updating student email to 'sco.doo@xyz.com'....");
        student.setEmail("sco.doo@xyz.com");

        // update the student
        studentDAO.update(student);

        // display the updated student
        System.out.println("Updated student: " + studentDAO.findById(studentId));
    }

    private void orderStudentsBy(StudentDAO studentDAO, String field){
        System.out.println("Ordering students by " + field + "....");
        var students = studentDAO.orderBy(field);

        for (Student student : students) {
            System.out.println(student);
        }
    }

    private void listAllStudents(StudentDAO studentDAO){
        System.out.println("Retrieving all students....");
        var students = studentDAO.findAll();

        for (Student student : students) {
            System.out.println(student);
        }
    }

    private void readStudent(StudentDAO studentDAO){

        // create a student object
        Student student = new Student("Mary", "Lester", "mary.les@abc.com");

        // save student
        studentDAO.save(student);

        // display id
        int id = student.getId();
        System.out.println("id of the saved student: " + id);

        // retrieve student based on the id
        Student retrievedStudent = studentDAO.findById(id);

        // display student
        System.out.println("Retrieved student: " + retrievedStudent);
    }

    private void createMultipleStudents(StudentDAO studentDAO) {

        System.out.println("Creating multiple students....");
        Student student1 = new Student("John", "Doe", "john.doe@abc.com");
        Student student2 = new Student("Mary", "Lic", "mary@abc.xom");
        Student student3 = new Student("Bonita", "Applebum", "bonita@applebum.com");

        System.out.println("Saving students....");
        studentDAO.save(student1);
        studentDAO.save(student2);
        studentDAO.save(student3);

        System.out.println("Saved students. Generated ids: " +
                student1.getId() + ", " +
                student2.getId() + ", " +
                student3.getId());
    }

    // Using interface (StudentDAO) instead of concrete class (StudentDAOImpl)
    // Benefits: loose coupling, easier testing, can swap implementations easily
    private void createStudent(StudentDAO studentDAO) {

        // Create a new student object with sample data
        System.out.println("Creating new student....");
        Student student = new Student("Paul", "Wall", "paul.wall@xyz.com");

        // Save student to database using JPA/Hibernate
        // The actual implementation (StudentDAOImpl) handles the database operation
        System.out.println("Saving student....");
        studentDAO.save(student);

        // Display the auto-generated ID from database
        System.out.println("Saved student. Generated id: " + student.getId());
    }
}

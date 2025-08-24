package com.mtie.cruddemo;

import com.mtie.cruddemo.dao.StudentDAO;
import com.mtie.cruddemo.dao.StudentDAOImpl;
import com.mtie.cruddemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO) {
		return runner -> {
			//System.out.println("hello");
			//createStudent(studentDAO);
			//readStudent(studentDAO);
			//queryForStudents(studentDAO);
			deleteStudentById(studentDAO,2);
		};
	}
	//public void createStudent(StudentDAO studentDAO){
	//System.out.println("Creating student object");
	//Student tempStudent=new Student("ram","raju","la@gmail.com");
	//Student tStudent=new Student("rammm","rajujj","gg@gmail.com");
	//System.out.println("saving the details");
	//studentDAO.save(tStudent);

	//}
	//public void readStudent(StudentDAO studentDAO) {
	//System.out.println("creating");
	//Student tStudent = new Student("dona", "duck", "ll@gmail.com");
	//studentDAO.save(tStudent);
	//int theId = tStudent.getId();
	//System.out.println("saved student id"+theId);
	//System.out.println("retriving student generated id"+theId);
	//Student myStudent=studentDAO.findById(theId);
	//System.out.println("found student"+myStudent);
	//public void queryForStudents(StudentDAO studentDAO) {
	//	List<Student> theStudent = studentDAO.findAll();
	//	for (Student tempStudent : theStudent) {
	//		System.out.println(tempStudent);
//		}
	//}
	public void deleteStudentById(StudentDAO studentDAO,int id)
	{
		studentDAO.deleteById(id);
		System.out.println("Deleted"+id);
	}
}


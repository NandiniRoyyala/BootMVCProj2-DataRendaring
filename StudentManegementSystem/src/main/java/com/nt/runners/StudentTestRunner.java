package com.nt.runners;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


import com.nt.entity.Student;
import com.nt.service.IStudentMgmService;
@Component
public class StudentTestRunner implements CommandLineRunner {
	@Autowired
    private IStudentMgmService service;
	//private List<Student> list;
	@Override
	public void run(String... args) throws Exception {
		
		//one student Inserted
		 Student student = new Student("Pujitha","hyd",19,30);
	        String result = service.insertStudent(student);
	       // System.out.println(result);
	    }
	
	

		//multiple students inserted
		Student student1=new Student("AMMU","hyd",20,30);
		Student student2=new Student("sindhu","mulapadu",19,60);
		Student student3=new Student("lucky","chennai",19,50);
	
		
		List<Student> studentList = List.of(student1, student2, student3);
		String student=service.saveAll(studentList);
		//System.out.println(student);


		
		// update one student
		/*String result = service.updateStudent(252,30);
        System.out.println(result);*/
		
		
		//update all students
		/*List<Student> list = List.of(student1, student2, student3);

		String result = service.updateAll(list);
		System.out.println(result);
		
        //delete one student
        /*int id = 103;  
        String result = service.delete(id);
        System.out.println(result);*/
       
		/*String msg=service.updateStudent(303, 10);
		System.out.println(msg);*/
		
	}

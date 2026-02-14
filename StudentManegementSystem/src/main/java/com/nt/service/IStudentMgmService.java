package com.nt.service;

import java.util.List;

import com.nt.entity.Student;

public interface IStudentMgmService {
	public String insertStudent(Student student);
	public String saveAll(List<Student> studentList);
	//public String updateStudent(int id,int marks) ;
	//String updateAll(List<Student> studentList);
    //public String delete(int id);
	
}

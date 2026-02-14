package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Student;
import com.nt.repositary.IStudentrepo;
@Service
public  class StudentMgmServiceImp implements IStudentMgmService {
	@Autowired
	private IStudentrepo repo;

	@Override
	public String insertStudent(Student student) {
		repo.save(student);
	return "student";
	}

	/*@Override
	public String updateAll(List<Student> studentList) {
		for (Student s : studentList) {
			if (s.getSid() != null) {
	        updateStudent(s.getSid(), s.getMarks());
	    }
		}
	    return "All students updated successfully";
	}*/
		
	
	@Override
	public String saveAll(List<Student> studentList) {
		List<Student> saved=repo.saveAll(studentList);
		return null;
	}
	}
	/*@Override
	public String updateStudent(int id,int marks) {
	    Optional<Student> opt=repo.findById(id);//Repo lo nunchi a ID tho student vunte, Optional object lo vastundi.
	    
	    if(opt.isPresent())//Optional lo student unda leda ani check chesthundi."
	    {
	    	Student student=opt.get();//Optional lo nunchi Student object ni theesthundi.
	    	int newmarks = student.getMarks() + 10;
	    	student.setMarks(newmarks);//Student object lo new marks set chesthundi.
	    	repo.save(student);//Update aina student object ni database lo malli save chesthundi.
	    	return id+"Student is updated"+newmarks;
	    }
	    return id+"student not founded";
	}*/

	
	/*@Override
	public String delete(int id) {
	    return repo.findById(id).map(student -> {
	        repo.deleteById(id);
	        return "Student " + id;
	    }).orElse("Delete ID " + id);*/
	
	
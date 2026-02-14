package com.nt.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.Student;

public interface IStudentrepo extends JpaRepository<Student, Integer> {

}

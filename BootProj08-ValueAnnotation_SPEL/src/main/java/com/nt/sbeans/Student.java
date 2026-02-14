package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component("stud")

public class Student {
	//Hard coded values
@Value("1001")
//Injected the values collected from the properties file
	private Integer sno;
@Value("${stud.name}")
	private String sname;
@Value("${stud.addrs}")
	private String addrs;
@Value("${stud.age}")
	private Float age;
@Value("${stud.college}")
	private String college;

@Autowired
private MarksInfo marks;

//using SPEL
@Value("#{marks.m1+marks.m2+marks.m3}")
private Float total;
@Value("#{marks.m3}")
private String isM3Paasred;
public Integer getSno() {
	return sno;
}
public void setSno(Integer sno) {
	this.sno = sno;
}
public String getSname() {
	return sname;
}
public void setSname(String sname) {
	this.sname = sname;
}
public String getAddrs() {
	return addrs;
}
public void setAddrs(String addrs) {
	this.addrs = addrs;
}
public Float getAge() {
	return age;
}
public void setAge(Float age) {
	this.age = age;
}
public String getCollege() {
	return college;
}
public void setCollege(String college) {
	this.college = college;
}
public MarksInfo getMarks() {
	return marks;
}
public void setMarks(MarksInfo marks) {
	this.marks = marks;
}
public Float getTotal() {
	return total;
}
public void setTotal(Float total) {
	this.total = total;
}
public String getIsM3Paasred() {
	return isM3Paasred;
}
public void setIsM3Paasred(String isM3Paasred) {
	this.isM3Paasred = isM3Paasred;
}


//injecting the values collected from the system properties




@Value("${os.name}")
   private String os_name;
 @Override
public String toString() {
	return "Student [sno=" + sno + ", sname=" + sname + ", addrs=" + addrs + ", age=" + age + ", college=" + college
			+ ", marks=" + marks + ", total=" + total + ", isM3Paasred=" + isM3Paasred + ", os_name=" + os_name
			+ ", user_name=" + user_name + ", pathData=" + pathData + "]";
}


// @Value("${os.user}")
 private String user_name;
 //injecting the values env variable
  @Value("${path}")
  private String pathData;
   
   


	
}

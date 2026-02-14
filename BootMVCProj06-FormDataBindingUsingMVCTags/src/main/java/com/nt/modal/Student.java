package com.nt.modal;

import java.util.Objects;

public class Student {
	
	private Integer sno;
	private String sname;
	private String saddrs="vij";
	private double avg=60.00;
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
	public String getSaddrs() {
		return saddrs;
	}
	public void setSaddrs(String saddrs) {
		this.saddrs = saddrs;
	}
	public double getAvg() {
		return avg;
	}
	public void setAvg(double avg) {
		this.avg = avg;
	}
	@Override
	public String toString() {
		return "Student [sno=" + sno + ", sname=" + sname + ", saddrs=" + saddrs + ", avg=" + avg + "]";
	}
	public Student(Integer sno, String sname, String saddrs, double avg) {
		super();
		this.sno = sno;
		this.sname = sname;
		this.saddrs = saddrs;
		this.avg = avg;
	}
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}

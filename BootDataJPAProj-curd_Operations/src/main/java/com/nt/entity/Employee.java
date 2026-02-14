package com.nt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {
	@Id
	private Integer eid;
	private String name;
	private double salary;
	private String Address;
	public Integer getEid() {
		return eid;
	}
	public void setEid(Integer eid) {
		this.eid = eid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", name=" + name + ", salary=" + salary + ", Address=" + Address + "]";
	}
	public Employee(Integer eid, String name, double salary, String address) {
		super();
		this.eid = eid;
		this.name = name;
		this.salary = salary;
		Address = address;
	}
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}

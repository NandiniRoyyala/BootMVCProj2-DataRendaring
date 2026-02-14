package com.nt.model;

import java.util.Objects;

public class Employee {
	private int eno;
	public int getEno() {
		return eno;
	}
	public void setEno(int eno) {
		this.eno = eno;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public String getDesg() {
		return desg;
	}
	@Override
	public String toString() {
		return "Employee [eno=" + eno + ", ename=" + ename + ", desg=" + desg + ", salary=" + salary + ", grossSalary="
				+ grossSalary + "]";
	}
	public void setDesg(String desg) {
		this.desg = desg;
	}
	public Float getSalary() {
		return salary;
	}
	public void setSalary(Float salary) {
		this.salary = salary;
	}
	public Float getGrossSalary() {
		return grossSalary;
	}
	public void setGrossSalary(Float grossSalary) {
		this.grossSalary = grossSalary;
	}
	private String ename;
	private String desg;
	private Float salary;
	private Float grossSalary;
	@Override
	public int hashCode() {
		return Objects.hash(desg, ename, eno, grossSalary, salary);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(desg, other.desg) && Objects.equals(ename, other.ename) && eno == other.eno
				&& Objects.equals(grossSalary, other.grossSalary) && Objects.equals(salary, other.salary);
	}
	

}

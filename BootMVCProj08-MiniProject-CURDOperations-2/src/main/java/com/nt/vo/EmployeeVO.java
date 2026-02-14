package com.nt.vo;


import java.util.Objects;

import jakarta.annotation.Nonnull;


import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;


@Table(name="Employee")
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class EmployeeVO {
	
	private Integer empno;
	@Nonnull
	private String name;
	@Nonnull
	private String addrs;
	@Nonnull
	private double sal;
	public Integer getEmpno() {
		return empno;
	}
	public void setEmpno(Integer empno) {
		this.empno = empno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddrs() {
		return addrs;
	}
	public void setAddrs(String addrs) {
		this.addrs = addrs;
	}
	public double getSal() {
		return sal;
	}
	public void setSal(double sal) {
		this.sal = sal;
	}
	@Override
	public String toString() {
		return "EmployeeVO [empno=" + empno + ", name=" + name + ", addrs=" + addrs + ", sal=" + sal + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(addrs, empno, name, sal);
	}
	
	
	public EmployeeVO(Integer empno, String name, String addrs, double sal) {
		super();
		this.empno = empno;
		this.name = name;
		this.addrs = addrs;
		this.sal = sal;
	}
	public EmployeeVO() {
		System.out.println("EmployeeVO.EmployeeVO()");
	}
	
	
	
}

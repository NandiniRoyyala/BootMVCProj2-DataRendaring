package com.nt.entity;

import java.time.LocalDateTime;
import java.util.Objects;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="Employee")
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Employee {
	//DATA PROPERTIES
	@Id
	@Column(name="EMP_NO")
	@SequenceGenerator(name="gen1",sequenceName = "EID_SEQ",initialValue = 1,allocationSize =1)
	@GeneratedValue(generator="gen1",strategy = GenerationType.SEQUENCE)
	private Integer empno;
	@Column(name="EMP_ENAME",length = 30)
	@Nonnull
	private String name;
	@Column(name="EMP_ADDERS",length = 30)
	@Nonnull
	private String addrs;
	@Column(name="EMP_sal",length = 30)
	@Nonnull
	private double sal;
	
	
	//Meta data properties
	@CreationTimestamp
	private LocalDateTime createdOn;
	@UpdateTimestamp
	private LocalDateTime updatedOn;
	@Version
	private Integer updateCount;
	@Column(length=30)
	private String createdBy;
	@Column(length=30)
	private String updatedBy;
	@Column(length=30)
	private String active_SW="active";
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
	
	
	public Employee(Integer empno, String name, String addrs, double sal) {
		super();
		this.empno = empno;
		this.name = name;
		this.addrs = addrs;
		this.sal = sal;
	}
	@Override
	public String toString() {
		return "Eployee [empno=" + empno + ", name=" + name + ", addrs=" + addrs + ", sal=" + sal + "]";
	}
	public Employee() {
		System.out.println("Eployee.Eployee()");
	}

}

package com.nt.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@NoArgsConstructor
@RequiredArgsConstructor
public class Politican {
	@SequenceGenerator(name = "gen1", sequenceName = "PID_SEQ",allocationSize=1)
	@GeneratedValue(generator = "gen1", strategy = GenerationType.SEQUENCE)
	@Id
	private Integer pid;

	@NonNull
	@Column(length = 30)
	private String pname;

	@NonNull
	private Boolean Indian;

	@NonNull
	@Column(length = 30)
	private String addrs;

	private LocalDate dob;
	private LocalTime tob;
	private LocalDateTime doj;

	public Integer getPid() {
		return pid;
	}

	public void setPid(Integer pid) {
		this.pid = pid;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public Boolean getIndian() {
		return Indian;
	}

	public void setIndian(Boolean indian) {
		Indian = indian;
	}

	public String getAddrs() {
		return addrs;
	}

	public void setAddrs(String addrs) {
		this.addrs = addrs;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public LocalTime getTob() {
		return tob;
	}

	public void setTob(LocalTime tob) {
		this.tob = tob;
	}

	public LocalDateTime getDoj() {
		return doj;
	}

	public void setDoj(LocalDateTime doj) {
		this.doj = doj;
	}

	public Politican() {
	}

	public Politican( String pname, Boolean indian, String addrs) {
		super();
		
		this.pname = pname;
		this.Indian = indian;
		this.addrs = addrs;
	}

	@Override
	public String toString() {
		return "Politican [pid=" + pid + ", pname=" + pname + ", Indian=" + Indian + ", addrs=" + addrs + ", dob=" + dob
				+ ", tob=" + tob + ", doj=" + doj + "]";
	}
	
	

}

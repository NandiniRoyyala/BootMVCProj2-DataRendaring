package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component("marks")

public class MarksInfo {
	
	@Value("${stud.marks1}")
	private Integer m1;
	@Value("${stud.marks2}")
	private String m2;
	@Value("${stud.marks3}")
	private String m3;
	@Value("${stud.marks4}")
    private String m4;
	@Override
	public String toString() {
		return "MarksInfo [m1=" + m1 + ", m2=" + m2 + ", m3=" + m3 + ", m4=" + m4 + "]";
	}
	public Integer getM1() {
		return m1;
	}
	public void setM1(Integer m1) {
		this.m1 = m1;
	}
	public String getM2() {
		return m2;
	}
	public void setM2(String m2) {
		this.m2 = m2;
	}
	public String getM3() {
		return m3;
	}
	public void setM3(String m3) {
		this.m3 = m3;
	}
	public String getM4() {
		return m4;
	}
	public void setM4(String m4) {
		this.m4 = m4;
	}
	public MarksInfo(Integer m1, String m2, String m3, String m4) {
		super();
		this.m1 = m1;
		this.m2 = m2;
		this.m3 = m3;
		this.m4 = m4;
	}
	public MarksInfo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}

// VotingEligibilityCheck.java
package com.nt.sbeans;


import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component("vec")
public class VotingEligibilityCheck {
	@Value("${voter.name}")
private String name;
	@Value("${voter.age}")
private float age;
private   LocalDate dov;


@PostConstruct
public void myInit() {
	System.out.println("VotingEligibilityCheck.myInit()");
	//Initilize the left  over properties
	dov=LocalDate.now();
	//validate important properties based values injection
	
	
	if(age<=0 || name==null ) 
		throw new IllegalArgumentException("invalid values for name,age");
		
	}
	public String FindVotingEligibility() {//this is the business method
		System.out.println("VotingEligibilityCheck.FindVotingEligibility()(B.method)");
	if(age<18)
		return "Mr/Miss/Mrs"+name+" u r not eligible for voting::verified on :"+dov;
	else
		return "Mr/Miss/Mrs"+name+"u r eligible for voting::verified on:"+dov;
	
}
@PreDestroy
public void myDestroy() {   
	System.out.println("CheckingVotingEligibility.myDestroy()");
	//nullyfy the properties
	name=null;
	age=0;
	name=null;
	dov=null;
}
}

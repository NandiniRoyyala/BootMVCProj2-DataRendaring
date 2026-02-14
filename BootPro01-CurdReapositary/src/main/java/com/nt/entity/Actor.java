//Actor.java
package com.nt.entity;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="JPA_ACTOR1")

public class Actor {
	@Id
	//@GeneratedValue(strategy=GenerationType.AUTO)
	//@GeneratedValue(strategy=GenerationType.SEQUENCE)
	@SequenceGenerator(name="gen1",sequenceName="ACTOR_ID",initialValue=100,allocationSize=1)
	@GeneratedValue(generator="gen1",strategy=GenerationType.SEQUENCE)
	@Column(name="Actor_ID")
	private Integer aid;
	@NonNull
	@Column(name="Actor_Name",length=30)
     private String aname;
	@NonNull
	@Column(name="Actor_Addrs",length=30)
	private String addrs;
	@NonNull
	@Column(name="Actor_Category",length=30)
	private String category;
	@NonNull
	@Column(name="Actor_Fee")
	private Double fee;
	
	public Actor(String string, String string2, String string3, double d) {
		// TODO Auto-generated constructor stub
	}
	public Integer getAid() {
		return aid;
	}
	public void setAid(Integer aid) {
		this.aid = aid;
	}
	public String getAname() {
		return aname;
		
	}
	public void setAname(String aname) {
		this.aname = aname;
	}
	public String getAddrs() {
		return addrs;
	}
	public void setAddrs(String addrs) {
		this.addrs = addrs;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public Double getFee() {
		return fee;
	}
	public void setFee(Double fee) {
		this.fee = fee;
	}
	@Override
	public String toString() {
		return "Actor [aid=" + aid + ", aname=" + aname + ", addrs=" + addrs + ", category=" + category + ", fee=" + fee
				+ "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(addrs, aid, aname, category, fee);
	}
		
	
	public Actor() {
		
	}
	
}

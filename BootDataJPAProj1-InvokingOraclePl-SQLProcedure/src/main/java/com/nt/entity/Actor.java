package com.nt.entity;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="JPA_ACTOR_TAB1")
public class Actor {
	@Id
	
	private Integer aid;
	@Nonnull
	private String name;
	@Nonnull
	private String addrs;
	@Nonnull
	private Double cat;
	public Integer getAid() {
		return aid;
	}
	public void setAid(Integer aid) {
		this.aid = aid;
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
	public Double getSla() {
		return cat;
	}
	public void setSla(Double cat) {
		this.cat = cat;
	}
	@Override
	public String toString() {
		return "Actor [aid=" + aid + ", name=" + name + ", addrs=" + addrs + ", sla=" + cat + "]";
	}
	public Actor(Integer aid, String name, String addrs, Double cat) {
		super();
		this.aid = aid;
		this.name = name;
		this.addrs = addrs;
		this.cat = cat;
	}
	public Actor() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}

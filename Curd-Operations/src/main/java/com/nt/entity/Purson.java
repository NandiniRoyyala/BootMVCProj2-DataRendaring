package com.nt.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Purson {
@Id
	private Integer  id;
	private String   name;
	private String   addrs;
	private String   college;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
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
	public String getCollege() {
		return college;
	}
	public void setCollege(String college) {
		this.college = college;
	}
	@Override
	public int hashCode() {
		return Objects.hash(addrs, college, id, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Purson other = (Purson) obj;
		return Objects.equals(addrs, other.addrs) && Objects.equals(college, other.college)
				&& Objects.equals(id, other.id) && Objects.equals(name, other.name);
	}
	@Override
	public String toString() {
		return "Purson [id=" + id + ", name=" + name + ", addrs=" + addrs + ", college=" + college + "]";
	}
	
	
	
}

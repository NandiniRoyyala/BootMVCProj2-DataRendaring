package com.nt.sbeans;

import java.util.Objects;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component("custdeatails")
@ConfigurationProperties(prefix="org.hcl")

public class CustomerDetails {
	private Integer id;
	private String name;
	private String addrs;
	private Float billamt;

	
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
	public Float getBillamt() {
		return billamt;
	}
	public void setBillamt(Float billamt) {
		this.billamt = billamt;
	}

public CustomerDetails(Integer id, String name, String addrs, Float billamt) {
	super();
	this.id = id;
	this.name = name;
	this.addrs = addrs;
	this.billamt = billamt;
}

public CustomerDetails() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public int hashCode() {
	return Objects.hash(addrs, billamt, id, name);
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	CustomerDetails other = (CustomerDetails) obj;
	return Objects.equals(addrs, other.addrs) && Objects.equals(billamt, other.billamt) && Objects.equals(id, other.id)
			&& Objects.equals(name, other.name);
}
@Override
public String toString() {
	return "CustomerDetails [id=" + id + ", name=" + name + ", addrs=" + addrs + ", billamt=" + billamt + "]";
}

}

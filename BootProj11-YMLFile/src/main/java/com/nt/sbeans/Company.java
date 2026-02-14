package com.nt.sbeans;

import java.util.Objects;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

//import lombok.Data;

//@Data
@Component("company")
@ConfigurationProperties(prefix="org.nit")
public class Company {
	
	private Integer id;
	private String name;
	private String addrs;
	private String size;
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
	public String getSize() {
		return size;
	}
	public void setSize(String size) {
		this.size = size;
	}
	@Override
	public String toString() {
		return "Company [id=" + id + ", name=" + name + ", addrs=" + addrs + ", size=" + size + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(addrs, id, name, size);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Company other = (Company) obj;
		return Objects.equals(addrs, other.addrs) && Objects.equals(id, other.id) && Objects.equals(name, other.name)
				&& Objects.equals(size, other.size);
	}
	

}

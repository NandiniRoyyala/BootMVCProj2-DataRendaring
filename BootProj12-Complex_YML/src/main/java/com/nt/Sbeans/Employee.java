package com.nt.Sbeans;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

//import lombok.Data;
@Component("emp")

@ConfigurationProperties(prefix="org.nit")
public class Employee {
	
	
	private Integer eno;
	private String ename;
	//array type
	private String[] favcolor;
	//collection type
	private List<String> nicknames;
	private Set<Long> phonenumber;
	private Map<String,Object> idDetails;
	// company name
	private Company company;
	public Integer getEno() {
		return eno;
	}
	public void setEno(Integer eno) {
		this.eno = eno;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public String[] getFavcolor() {
		return favcolor;
	}
	public void setFavcolor(String[] favcolor) {
		this.favcolor = favcolor;
	}
	public List<String> getNicknames() {
		return nicknames;
	}
	public void setNicknames(List<String> nicknames) {
		this.nicknames = nicknames;
	}
	public Set<Long> getPhonenumber() {
		return phonenumber;
	}
	public void setPhonenumber(Set<Long> phonenumber) {
		this.phonenumber = phonenumber;
	}
	public Map<String, Object> getIdDetails() {
		return idDetails;
	}
	public void setIdDetails(Map<String, Object> idDetails) {
		this.idDetails = idDetails;
	}
	public Company getCompany() {
		return company;
	}
	public void setCompany(Company company) {
		this.company = company;
	}
	@Override
	public String toString() {
		return "Employee [eno=" + eno + ", ename=" + ename + ", favcolor=" + Arrays.toString(favcolor) + ", nicknames="
				+ nicknames + ", phonenumber=" + phonenumber + ", idDetails=" + idDetails + ", company=" + company
				+ "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + Arrays.hashCode(favcolor);
		result = prime * result + Objects.hash(company, ename, eno, idDetails, nicknames, phonenumber);
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(company, other.company) && Objects.equals(ename, other.ename)
				&& Objects.equals(eno, other.eno) && Arrays.equals(favcolor, other.favcolor)
				&& Objects.equals(idDetails, other.idDetails) && Objects.equals(nicknames, other.nicknames)
				&& Objects.equals(phonenumber, other.phonenumber);
	}

}

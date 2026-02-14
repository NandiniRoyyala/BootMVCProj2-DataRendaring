package com.nt.entity;

import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="JPA_PLAYER")
@AllArgsConstructor
@RequiredArgsConstructor
public class IPLPlayer{
	@Id
	@SequenceGenerator(name="gen1",sequenceName = "PID_seq",initialValue = 100,allocationSize = 1)
	@GeneratedValue(generator="gen1",strategy = GenerationType.SEQUENCE)
	private Integer pid;
	@Column(length=30)
	@NonNull
	private String pname;
	@Column(length=30)
	@NonNull
	private String paddrs;
	private Double price;
	
	@ManyToOne(targetEntity = IPLTeam.class,cascade = CascadeType.ALL)
	@JoinColumn(name="TEAM_ID",referencedColumnName = "TID")
	private IPLTeam team;

	@Override
	public String toString() {
		return "IPLPlayer [pid=" + pid + ", pname=" + pname + ", paddrs=" + paddrs + ", price=" + price + "]";
	}

	public IPLPlayer(Integer pid, String pname, String paddrs, Double price) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.paddrs = paddrs;
		this.price = price;
	}

	public IPLPlayer() {
		System.out.println("IPELPlayer::0-Param Constructer");
	}

	@Override
	public int hashCode() {
		return Objects.hash(paddrs, pid, pname, price);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		IPLPlayer other = (IPLPlayer) obj;
		return Objects.equals(paddrs, other.paddrs) && Objects.equals(pid, other.pid)
				&& Objects.equals(pname, other.pname) && Objects.equals(price, other.price);
	}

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

	public String getPaddrs() {
		return paddrs;
	}

	public void setPaddrs(String paddrs) {
		this.paddrs = paddrs;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public IPLTeam getTeam() {
		return team;
	}

	public void setTeam(IPLTeam team) {
		this.team = team;
	}


	

}

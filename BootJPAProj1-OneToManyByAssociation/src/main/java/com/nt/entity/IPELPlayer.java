package com.nt.entity;

import java.io.Serializable;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="JPA_PLAYER")
@Setter
@Getter
@AllArgsConstructor
@RequiredArgsConstructor
public class IPELPlayer implements Serializable {
	@Id
	@SequenceGenerator(name="gen1",sequenceName = "PID_SEQ",initialValue = 100,allocationSize = 1)
	@GeneratedValue(generator = "gen1",strategy =GenerationType.SEQUENCE )
	private Integer pid;
	@Column(length=30)
	@NonNull
	private String name;
	@Column(length=30)
	@NonNull
	private String addrs;
	private Double price;
	
	
	@ManyToOne(targetEntity = IPLTeam.class,cascade = CascadeType.ALL,fetch=FetchType.LAZY)
	@JoinColumn(name="TEAM_ID",referencedColumnName = "TID")
	  private IPLTeam team;


	@Override
	public String toString() {
		return "IPELPlayer [pid=" + pid + ", name=" + name + ", addrs=" + addrs + ", price=" + price + "]";
	}


	public IPELPlayer(@NonNull String name, @NonNull String addrs, Double price) {
		super();
		this.name = name;
		this.addrs = addrs;
		this.price = price;
	}


	public IPELPlayer() {
		System.out.println("IPELPlayer::0-Param Constructer");
	}


	public Integer getPid() {
		return pid;
	}


	public void setPid(Integer pid) {
		this.pid = pid;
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

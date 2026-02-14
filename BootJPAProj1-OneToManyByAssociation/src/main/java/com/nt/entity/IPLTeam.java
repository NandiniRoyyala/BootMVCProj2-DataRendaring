package com.nt.entity;

import java.io.Serializable;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
@Table(name="JPA_TEAM")
@Entity
@Setter
@Getter
@AllArgsConstructor
@RequiredArgsConstructor
public class IPLTeam implements Serializable{
	@Id
	@SequenceGenerator(name="gen1",sequenceName = "ID_SEQ",initialValue = 1,allocationSize = 1)
	@GeneratedValue(generator = "gen1",strategy = GenerationType.SEQUENCE)
	private Integer tid;
	@Column(length=30)
	@NonNull
	private String  name;
	@Column(length=30)
	@NonNull
	private String owener;
	@Column(length=30)
	@NonNull
	private String captain;  
	     
	
	@OneToMany(targetEntity=IPELPlayer.class,cascade = CascadeType.ALL,mappedBy="team",fetch=FetchType.LAZY)
	//@JoinColumn(name="TEAM_ID",referencedColumnName = "TID")
	private Set<IPELPlayer> player;



	@Override
	public String toString() {
		return "IPLTeam [tid=" + tid + ", name=" + name + ", owener=" + owener + ", captain=" + captain + "]";
	}
	


	public IPLTeam(@NonNull String name, @NonNull String owener, @NonNull String captain) {
		super();
		this.name = name;
		this.owener = owener;
		this.captain = captain;
	}



	public IPLTeam() {
		System.out.println("IPlTeam::0-param Constucter");
	}



	public Integer getTid() {
		return tid;
	}



	public void setTid(Integer tid) {
		this.tid = tid;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public String getOwener() {
		return owener;
	}



	public void setOwener(String owener) {
		this.owener = owener;
	}



	public String getCaptain() {
		return captain;
	}



	public void setCaptain(String captain) {
		this.captain = captain;
	}



	public Set<IPELPlayer> getPlayer() {
		return player;
	}



	public void setPlayer(Set<IPELPlayer> player) {
		this.player = player;
	}
	

}

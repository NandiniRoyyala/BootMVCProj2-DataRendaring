package com.nt.entity;

import java.util.Objects;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Table
@Entity
@AllArgsConstructor
@RequiredArgsConstructor
public class IPLTeam {
	@Id
	@SequenceGenerator(name="gen1",sequenceName = "TID_SEQ",initialValue=1,allocationSize = 1)
	@GeneratedValue(generator="gen1",strategy = GenerationType.SEQUENCE)
	private Integer tid;
	@Column(length=30)
	@NonNull
	private String tname;
	@Column(length=30)
	@NonNull
	private String owner;
	@Column(length=30)
	@NonNull
	private String captain;
	
	@OneToMany(targetEntity = IPLPlayer.class,cascade=CascadeType.ALL)
	@JoinColumn(name="TEAM_ID",referencedColumnName = "TID")
	private Set<IPLPlayer> player;


	@Override
	public String toString() {
		return "IPLTeam [tid=" + tid + ", tname=" + tname + ", owner=" + owner + ", captain=" + captain + "]";
	}


	public IPLTeam(Integer tid, String tname, String owner, String captain) {
		super();
		this.tid = tid;
		this.tname = tname;
		this.owner = owner;
		this.captain = captain;
	}


	public IPLTeam() {
		System.out.println("IPlTeam::0-param Constucter");
	}


	@Override
	public int hashCode() {
		return Objects.hash(captain, owner, tid, tname);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		IPLTeam other = (IPLTeam) obj;
		return Objects.equals(captain, other.captain) && Objects.equals(owner, other.owner)
				&& Objects.equals(tid, other.tid) && Objects.equals(tname, other.tname);
	}


	public Integer getTid() {
		return tid;
	}


	public void setTid(Integer tid) {
		this.tid = tid;
	}


	public String getTname() {
		return tname;
	}


	public void setTname(String tname) {
		this.tname = tname;
	}


	public String getOwner() {
		return owner;
	}


	public void setOwner(String owner) {
		this.owner = owner;
	}


	public String getCaptain() {
		return captain;
	}


	public void setCaptain(String captain) {
		this.captain = captain;
	}


	public Set<IPLPlayer> getPlayer() {
		return player;
	}


	public void setPlayer(Set<IPLPlayer> player) {
		this.player = player;
	}
     

}

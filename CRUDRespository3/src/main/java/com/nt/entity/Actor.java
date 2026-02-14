package com.nt.entity;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "JPA_ACTOR_INFO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Actor {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "AID", length = 30)
	private Integer aid;

	@Column(name = "ANAME", length = 30)
	@Nonnull
	private String name;

	@Column(name = "ADDR", length = 30)
	@Nonnull
	private String addr;

	@Column(name = "CATEGORY", length = 30)
	@NonNull
	private String category;

	@Column(name = "CONTACT_NO", length = 30)
	@NonNull
	private Long contactnumber;

	@Column(name = "FEE", length = 30)
	@NonNull
	private Double fee;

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

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Long getContactnumber() {
		return contactnumber;
	}

	public void setContactnumber(Long contactnumber) {
		this.contactnumber = contactnumber;
	}

	public Double getFee() {
		return fee;
	}

	public void setFee(Double fee) {
		this.fee = fee;
	}

	@Override
	public String toString() {
		return "Actor [aid=" + aid + ", name=" + name + ", addr=" + addr + ", category=" + category + ", contactnumber="
				+ contactnumber + ", fee=" + fee + "]";
	}

	public Actor(Integer aid, String name, String addr, @NonNull String category, @NonNull Long contactnumber,
			@NonNull Double fee) {
		super();
		this.aid = aid;
		this.name = name;
		this.addr = addr;
		this.category = category;
		this.contactnumber = contactnumber;
		this.fee = fee;
	}

	public Actor() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}

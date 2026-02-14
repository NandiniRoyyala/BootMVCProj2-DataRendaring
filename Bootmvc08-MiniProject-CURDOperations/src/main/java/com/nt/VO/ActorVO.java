package com.nt.VO;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="Actor11")
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class ActorVO{
	
	@Id
	@SequenceGenerator(name="gen1",sequenceName="ACTOR11_ID_SEQ",initialValue=1,allocationSize=1)
	@GeneratedValue(generator="gen1",strategy=GenerationType.SEQUENCE)
	private Integer id;
	
	@Column(length=20,name="student_name")
	@NonNull
	private String name;
	
	@Column(length=30,name="student_addrs")
	@NonNull
	private String addrs;
	
	@Column(length=30,name="student_category")
	@NonNull
	private String category;
	
	@Column(length=40,name="student_fees")
	@NonNull
	private double fee;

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

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public double getFee() {
		return fee;
	}

	public void setFee(double fee) {
		this.fee = fee;
	}

	public ActorVO() {
		super();
	}

	public ActorVO(Integer id, String name, String addrs, String category, double fee) {
		super();
		this.id = id;
		this.name = name;
		this.addrs = addrs;
		this.category = category;
		this.fee = fee;
	}

	@Override
	public String toString() {
		return "ActorVO [id=" + id + ", name=" + name + ", addrs=" + addrs + ", category=" + category + ", fee=" + fee
				+ "]";
	}

	
	
	
}

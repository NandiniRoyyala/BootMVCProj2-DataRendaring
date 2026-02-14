package com.nt.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="Actor11")
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class ActorEntity {
	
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
	
	
	
	//metadata
	@CreationTimestamp
	private LocalDateTime createdOn;
	@UpdateTimestamp
	private LocalDateTime updatedOn;
	@Version
	private Integer updateCount;
	@Column(length=30)
	private String createdBy;
	@Column(length=30)
	private String updatedBy;
	@Column(length=30)
	private String active_SW="active";
	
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

	public LocalDateTime getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(LocalDateTime createdOn) {
		this.createdOn = createdOn;
	}

	public LocalDateTime getUpdatedOn() {
		return updatedOn;
	}

	public void setUpdatedOn(LocalDateTime updatedOn) {
		this.updatedOn = updatedOn;
	}

	public Integer getUpdateCount() {
		return updateCount;
	}

	public void setUpdateCount(Integer updateCount) {
		this.updateCount = updateCount;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getActive_SW() {
		return active_SW;
	}

	public void setActive_SW(String active_SW) {
		this.active_SW = active_SW;
	}

	//default constructor
	public ActorEntity() {
		super();
	}

	public ActorEntity(Integer id, String name, String addrs, String category, double fee, LocalDateTime createdOn,
			LocalDateTime updatedOn, Integer updateCount, String createdBy, String updatedBy, String active_SW) {
		super();
		this.id = id;
		this.name = name;
		this.addrs = addrs;
		this.category = category;
		this.fee = fee;
		this.createdOn = createdOn;
		this.updatedOn = updatedOn;
		this.updateCount = updateCount;
		this.createdBy = createdBy;
		this.updatedBy = updatedBy;
		this.active_SW = active_SW;
	}

	@Override
	public String toString() {
		return "ActorEntity [id=" + id + ", name=" + name + ", addrs=" + addrs + ", category=" + category + ", fee="
				+ fee + ", createdOn=" + createdOn + ", updatedOn=" + updatedOn + ", updateCount=" + updateCount
				+ ", createdBy=" + createdBy + ", updatedBy=" + updatedBy + ", active_SW=" + active_SW + "]";
	}
	
	
	
	
	
	
}

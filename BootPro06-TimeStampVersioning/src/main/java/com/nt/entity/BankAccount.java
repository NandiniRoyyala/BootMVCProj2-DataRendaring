package com.nt.entity;

import java.time.LocalDateTime;
import java.util.Objects;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
//import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@RequiredArgsConstructor
public class BankAccount {
	//Data properties
	@SequenceGenerator(name ="gen1",sequenceName="acno_seq",initialValue=100000000,allocationSize=1)
	@GeneratedValue(generator="gen1",strategy=GenerationType.SEQUENCE)
	@Id
	private Long acno;
	//@NonNull
	@Column(length=30)
	private String owner;
	//@NonNull
	@Column(length=30)
	private String type="savings";
	//@NonNull
	private Double balance;
	
	
	
	//Meta Data properties
	@Version
	private Integer updateCount;
	@CreationTimestamp
	@Column(insertable=false,updatable=true)
	private LocalDateTime CreatedOn;
	@UpdateTimestamp
	@Column(insertable=false,updatable=true)
	private LocalDateTime lastUpdatedOn;
	@Column(length=10)
	private String activeSW="active";
	@Column(length=20)
	private String updatedBy;
	public Long getAcno() {
		return acno;
	}
	public void setAcno(Long acno) {
		this.acno = acno;
	}
	public String getOwner() {
		return owner;
	}
	public void setOwner(String owner) {
		this.owner = owner;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public Double getBalance() {
		return balance;
	}
	public void setBalance(Double balance) {
		this.balance = balance;
	}
	public Integer getUpdateCount() {
		return updateCount;
	}
	public void setUpdateCount(Integer updateCount) {
		this.updateCount = updateCount;
	}
	public LocalDateTime getCreatedOn() {
		return CreatedOn;
	}
	public void setCreatedOn(LocalDateTime createdOn) {
		CreatedOn = createdOn;
	}
	@Override
	public int hashCode() {
		return Objects.hash(CreatedOn, acno, activeSW, balance, lastUpdatedOn, owner, type, updateCount, updatedBy);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		BankAccount other = (BankAccount) obj;
		return Objects.equals(CreatedOn, other.CreatedOn) && Objects.equals(acno, other.acno)
				&& Objects.equals(activeSW, other.activeSW) && Objects.equals(balance, other.balance)
				&& Objects.equals(lastUpdatedOn, other.lastUpdatedOn) && Objects.equals(owner, other.owner)
				&& Objects.equals(type, other.type) && Objects.equals(updateCount, other.updateCount)
				&& Objects.equals(updatedBy, other.updatedBy);
	}
	@Override
	public String toString() {
		return "BankAccount [acno=" + acno + ", owner=" + owner + ", type=" + type + ", balance=" + balance
				+ ", updateCount=" + updateCount + ", CreatedOn=" + CreatedOn + ", lastUpdatedOn=" + lastUpdatedOn
				+ ", activeSW=" + activeSW + ", updatedBy=" + updatedBy + "]";
	}
	public LocalDateTime getLastUpdatedOn() {
		return lastUpdatedOn;
	}
	public void setLastUpdatedOn(LocalDateTime lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}
	public String getActiveSW() {
		return activeSW;
	}
	public void setActiveSW(String activeSW) {
		this.activeSW = activeSW;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

}

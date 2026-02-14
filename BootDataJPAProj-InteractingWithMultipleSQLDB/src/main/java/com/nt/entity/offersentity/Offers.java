package com.nt.entity.offersentity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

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
@Table(name="MDB_OFFERS")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor
public class Offers {
	@Id
	@SequenceGenerator(name="gen1",sequenceName = "OFFER_ID_SEQ1",initialValue=1000,allocationSize=1)
	@GeneratedValue(generator="gen1",strategy = GenerationType.SEQUENCE)
	private Integer pid;
@Column(length=30)
@ NonNull
	private String Offerid;
@NonNull
	private String name;
@NonNull
	private Double discount;
@NonNull
private LocalDate expiryDate;
public Offers(String name, double discount, LocalDate expiryDate) {
	this.name=name;
	this.discount=discount;
	this.expiryDate=expiryDate;
}
public Integer getPid() {
	return pid;
}
public void setPid(Integer pid) {
	this.pid = pid;
}
public String getOfferid() {
	return Offerid;
}
public void setOfferid(String offerid) {
	Offerid = offerid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public Double getDiscount() {
	return discount;
}
public void setDiscount(Double discount) {
	this.discount = discount;
}

public LocalDate getExpiryDate() {
	return expiryDate;
}
public void setExpiryDate(LocalDate expiryDate) {
	this.expiryDate = expiryDate;
}
@Override
public int hashCode() {
	return Objects.hash(Offerid, discount, expiryDate, name, pid);
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Offers other = (Offers) obj;
	return Objects.equals(Offerid, other.Offerid) && Objects.equals(discount, other.discount)
			&& Objects.equals(expiryDate, other.expiryDate) && Objects.equals(name, other.name)
			&& Objects.equals(pid, other.pid);
}
@Override
public String toString() {
	return "Offers [pid=" + pid + ", Offerid=" + Offerid + ", name=" + name + ", discount=" + discount + ", expiryDate="
			+ expiryDate + "]";
}

}
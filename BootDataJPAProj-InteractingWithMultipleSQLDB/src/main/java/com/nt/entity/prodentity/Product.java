package com.nt.entity.prodentity;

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
@Table(name="MDB_PRODUCT")
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor
public class Product {
	@Id
	@SequenceGenerator(name="gen1",sequenceName = "PROD_ID_SEQ1",initialValue=1,allocationSize=1)
	@GeneratedValue(generator="gen1",strategy = GenerationType.SEQUENCE)
	private Integer pid;
@Column(length=30)
@ NonNull
	private String pname;
@NonNull
	private Double price;
@NonNull
	private Double quality;
public Product(String string, double d, double e) {
	// TODO Auto-generated constructor stub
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
public Double getPrice() {
	return price;
}
public void setPrice(Double price) {
	this.price = price;
}
public Double getQuality() {
	return quality;
}
public void setQuality(Double quality) {
	this.quality = quality;
}
@Override
public int hashCode() {
	return Objects.hash(pid, pname, price, quality);
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Product other = (Product) obj;
	return Objects.equals(pid, other.pid) && Objects.equals(pname, other.pname) && Objects.equals(price, other.price)
			&& Objects.equals(quality, other.quality);
}
@Override
public String toString() {
	return "Product [pid=" + pid + ", pname=" + pname + ", price=" + price + ", quality=" + quality + "]";
}
	

}

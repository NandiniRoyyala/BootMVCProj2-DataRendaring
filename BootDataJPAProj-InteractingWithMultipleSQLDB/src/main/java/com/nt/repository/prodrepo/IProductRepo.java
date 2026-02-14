package com.nt.repository.prodrepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.offersentity.Offers;
import com.nt.entity.prodentity.Product;

public interface IProductRepo extends JpaRepository<Product, Integer> {

}
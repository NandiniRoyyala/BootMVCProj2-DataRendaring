package com.nt.service;

import com.nt.entity.offersentity.Offers;
import com.nt.entity.prodentity.Product;

public interface IECommerceMgmtService {
	public String saveProductAndOffers(Product product,Offers offer);

}

package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.nt.entity.offersentity.Offers;
import com.nt.entity.prodentity.Product;
import com.nt.repository.offersrepo.IOffersRepo;
import com.nt.repository.prodrepo.IProductRepo;
@Service
public class ECommerceStoreMgmtServiceImpl implements IECommerceMgmtService {
	@Autowired
	private IProductRepo prodrepo;
	@Autowired
	private IOffersRepo offersrepo;

	@Override
	@Transactional(propagation=Propagation.REQUIRED)
	public String saveProductAndOffers(Product product, Offers offer) {
		int idValue1=prodrepo.save(product).getPid();
		String idValue2=offersrepo.save(offer).getOfferid();
		return "product is saved with idValue:"+idValue1+"Offers are saved with idValue::"+idValue2;
	}

}

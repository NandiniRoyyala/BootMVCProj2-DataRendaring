package com.nt.runners;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.offersentity.Offers;
import com.nt.entity.prodentity.Product;
import com.nt.repository.offersrepo.IOffersRepo;
import com.nt.repository.prodrepo.IProductRepo;
import com.nt.service.IECommerceMgmtService;
@Component
public class MultiDataSOurceRunner implements CommandLineRunner {
	@Autowired
	private IECommerceMgmtService MgmtService;
	@Autowired
	private IOffersRepo offerrepo;

	@Override
	public void run(String... args) throws Exception {
		//save object
		try {
		/*Product prod=new Product("table",100.0,60000.00);
				                       new Product("chair",10.0,60000.00),
				                       new Product("sofa",11.0,62000.00)
				                       
		System.out.println("products are saved");
		System.out.println("========================");
		Offers offer=new Offers("Buy1-get1","BIG1",100.0,LocalDateTime.of(2021,11,20,10,11)),
				                         new Offers("Buy1-get2","BIG2",200.0,LocalDateTime.of(2021,11,20,10,11)),
				                         new Offers("Buy1-get3","BIG3",100.0,LocalDateTime.of(2021,11,20,10,11))));
		System.out.println("Offers are saved");
		System.out.println("=========================");
		System.out.println("===============display records(product)===============");
		prodrepo.findAll().forEach(System.out::println);
		System.out.println("----------------------------");
		System.out.println("================display recods(offers)================");
		offerrepo.findAll().forEach(System.out::println);*/
			Product prod=new Product("table",8499.0,56.0);
			Offers offer=new Offers("sale",10.0,LocalDate.of(2025,11, 30));
			String msg=MgmtService.saveProductAndOffers(prod,offer);
			System.out.println(msg);
		}
		catch(Exception e) {
			e.printStackTrace();
			
		}
			
			
	}		
}

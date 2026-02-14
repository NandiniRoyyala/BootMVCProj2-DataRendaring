package com.nt.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Actor;
import com.nt.service.IActorMgmtService;

@Component
public class CurdRepositoryTestRunner implements CommandLineRunner {
	@Autowired
private IActorMgmtService actorService;
	@Override
	public void run(String... args) throws Exception {
		
	/*try {
		Actor actor=new Actor();
		actor.setAname("Babi");
		actor.setAddrs("vij");
		actor.setCategory("hero");
		actor.setFee(90000.00);
		//invoke the metods
		String msg=actorService.registorActor(actor);
		System.out.println(msg);
		
		
	}
catch(Exception e) {
	e.printStackTrace();
}*/
	
	try {
		Actor actor1=new Actor("naveen","hyd","hero",90000.00);
		Actor actor2=new Actor("nandini","hyd","heroine",90000.00);
		Actor actor3=new Actor("babi","hyd","hero",90000.00);
		Actor actor4=new Actor("Sudheer","hyd","hero",90000.00);
		//String msg = actorService.registerActor(List.of(actor1,actor2,actor3,actor4));
		//System.out.println(msg);
		String insertAll=actorService.insertAll(List.of(actor1,actor2,actor3,actor4));
		System.out.println(insertAll);
	
	}
	catch(Exception e) {
		e.printStackTrace();
	}
		
	}

}

package com.nt.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Actor;
import com.nt.service.IActorMgmService;
@Component
public class PLSQLTestRunner implements CommandLineRunner {
	@Autowired
	private IActorMgmService actorService;
	

	@Override
	public void run(String... args) throws Exception {
		List<Actor>list=actorService.showActorsByCategities("name","hyd","hero");
		list.forEach(System.out::println);
		
		

	}

}

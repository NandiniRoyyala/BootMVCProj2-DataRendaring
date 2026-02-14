package com.nt.runners;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.IPELPlayer;
import com.nt.entity.IPLTeam;
import com.nt.service.IIPLLeagueMgmService;
@Component
public class OneToManyAssociationTestRunner implements CommandLineRunner {
	@Autowired
	private IIPLLeagueMgmService leagueService;

	@Override
	public void run(String... args) throws Exception {
		
		try {
			IPLTeam team=new IPLTeam("csk","Srinivasan","Ruthraj");
			IPELPlayer player1=new IPELPlayer("Dhoni","ranchi",500000.00);
			IPELPlayer player2=new IPELPlayer("Ruthraj","pune",3000000.00);
			
			leagueService.setPlayers(Set.of(player1,player2));
			
			
			//use service
			String msg=leagueService.registerIPLTeam(team);
			System.out.println(msg);
			
		}
		catch(Exception e) {
		e.printStackTrace();
		}
		
		

	}

}

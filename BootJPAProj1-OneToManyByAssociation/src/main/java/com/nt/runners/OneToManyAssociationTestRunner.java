package com.nt.runners;

import java.util.HashSet;
import java.util.List;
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
		leagueService.saveDataUsingParent();
		
//		try {
//			IPLTeam team=new IPLTeam("csk","Srinivasan","Ruthraj");
//			IPELPlayer player1=new IPELPlayer("Dhoni","ranchi",500000.00);
//			IPELPlayer player2=new IPELPlayer("Ruthraj","pune",3000000.00);
//			//assign parent to childs
//			
//		player1.setTeam(team);player2.setTeam(team);
//	
//		
//			//assign childs to parent
//	  team.setPlayer(Set.of(player1,player2);
//			
//			//use service
//			String msg=leagueService.registerIPLTeam(team);
//			System.out.println(msg);
//			
//		}
//		catch(Exception e) {
//		e.printStackTrace();
//		}
		
		
//		try {
//		IPLTeam team=new IPLTeam("SRH","Srinivasan","Ruthraj");
//			IPELPlayer player1=new IPELPlayer("Cummins","ranchi",500000.00);
//			IPELPlayer player2=new IPELPlayer("Klassan","pune",3000000.00);
//		//assign parent to childs
//		player1.setTeam(team);player2.setTeam(team);
//			
//			//assain childs to parrent
//			Set<IPELPlayer> childs=new HashSet<>();
//			childs.add(player1);childs.add(player2);
//			team.setPlayer(childs);
//			//prepare list of having players
//			List<IPELPlayer>list=List.of(player1,player2);
//			
//			
//			
//			//use service
//			String msg=leagueService.registerIPELPlayer(list);
//			System.out.println(msg);
//			
//		}
//		catch(Exception e) {
//		e.printStackTrace();
//		}
//	
	}
}

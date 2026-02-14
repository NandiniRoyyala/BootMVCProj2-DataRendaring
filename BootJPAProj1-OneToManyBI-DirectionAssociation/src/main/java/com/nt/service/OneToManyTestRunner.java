package com.nt.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.IPLPlayer;
import com.nt.entity.IPLTeam;
import com.nt.runner.IIPLLeagueMagService;
//@Component
public class OneToManyTestRunner implements CommandLineRunner {
	@Autowired
	private IIPLLeagueMagService leaguesevice;

	@Override
	public void run(String... args) throws Exception {
	/*	try {
			IPLTeam team =new IPLTeam(null, "CSK","Srinivasan","Ruturaj");
			IPLPlayer player1=new IPLPlayer(null, "dhoni","ranchi",400000.00);
			IPLPlayer player2=new IPLPlayer(null, "Ruthuraj","pune",400000.00);
			//assign parent to child
			player1.setTeam(team);
			player2.setTeam(team);
			
			//assain childs to parrent
			team.setPlayer(Set.of(player1,player2));
			
			
			//use service
			String msg=leaguesevice.registerIPLTeam(team);
			System.out.println(msg);
		}
		catch(Exception e) {
			e.printStackTrace();
		}*/
		
		
		try {
			IPLTeam team =new IPLTeam(null, "SRH","Srinivasan","Ruturaj");
			IPLPlayer player1=new IPLPlayer(null, "Cummins","ranchi",400000.00);
			IPLPlayer player2=new IPLPlayer(null, "Klassan","pune",400000.00);
			//assign parent to child
			player1.setTeam(team);
			player2.setTeam(team);
			
			//assain childs to parrent
			//team.setPlayer(Set.of(player1,player2));
			Set<IPLPlayer> childs=new HashSet<>();
			childs.add(player1);childs.add(player2);
			team.setPlayer(childs);
			
			//prepared list having players
			List<IPLPlayer>list=List.of(player1,player2);
			
			
			//use service
			String msg=leaguesevice.registerIPLPlayers(list);
			System.out.println(msg);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}

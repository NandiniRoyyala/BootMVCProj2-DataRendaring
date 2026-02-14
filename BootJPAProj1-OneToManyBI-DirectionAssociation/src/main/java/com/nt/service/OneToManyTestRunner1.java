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
@Component
public class OneToManyTestRunner1 implements CommandLineRunner {
	@Autowired
	private IIPLLeagueMagService leaguesevice;

	@Override
	public void run(String... args) throws Exception {
		try {
			List<IPLTeam>list=leaguesevice.showAllTeamsAndPlayeres();
			list.forEach(team->{
				System.out.println("team(parent)::"+team);
				Set<IPLPlayer> player=team.getPlayer();
				player.forEach(players->{
					System.out.println("player(childs)"+player);
				});
				System.out.println("=========================");
			});
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	
	}
}
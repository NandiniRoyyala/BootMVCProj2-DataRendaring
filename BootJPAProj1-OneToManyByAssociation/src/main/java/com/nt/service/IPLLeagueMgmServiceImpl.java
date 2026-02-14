package com.nt.service;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.BootJpaProj1OneToManyByAssociationApplication;
import com.nt.entity.IPELPlayer;
import com.nt.entity.IPLTeam;
import com.nt.repository.IPELPlayerRepository;
import com.nt.repository.IPLTeamRepository;

@Service
public class IPLLeagueMgmServiceImpl implements IIPLLeagueMgmService {

   

//    private final OneToManyAssociationTestRunner oneToManyAssociationTestRunner;
	@Autowired
	private IPLTeamRepository teamRepo;
	@Autowired
	private IPELPlayerRepository playerRepo;

   

	@Override
	public String registerIPLTeam(IPLTeam team) {
		int idVal=teamRepo.save(team).getTid();
		return "Team saved having player with the id value::"+idVal;
	}



	@Override
	public String registerIPELPlayer(List<IPELPlayer> list) {
		//use repo
		List<IPELPlayer> list=Arrays.asList(player1,player2);
		List<IPLELPlayer> savesList=playerRepo.saveAll(list);
		
		return null;
	}
}
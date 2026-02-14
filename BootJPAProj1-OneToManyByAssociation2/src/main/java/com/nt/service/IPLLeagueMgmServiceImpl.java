package com.nt.service;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.IPELPlayer;
import com.nt.entity.IPLTeam;
import com.nt.repository.IPELPlayerRepository;
import com.nt.repository.IPLTeamRepository;

@Service
public class IPLLeagueMgmServiceImpl implements IIPLLeagueMgmService {
	@Autowired
	private IPLTeamRepository teamRepo;
	@Autowired
	private IPELPlayerRepository playerRepo;

	@Override
	public String registerIPLTeam(IPLTeam team) {
		int idVal=teamRepo.save(team).getTid();
		return "Team saved having player with the id value::"+idVal;
	}
	public void setPlayers(Set<IPELPlayer> of) {
		List<IPELPlayer> saveAll = playerRepo.saveAll(of);
		System.out.println(saveAll);
	}

}

package com.nt.runner;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.IPLPlayer;
import com.nt.entity.IPLTeam;
import com.nt.repository.IPLPlayerRepository;
import com.nt.repository.IPLTeamRepository;
@Service
public class IPLLeagueMgmImplService implements IIPLLeagueMagService {
	@Autowired
	private IPLTeamRepository teamrepo;
	@Autowired
	private IPLPlayerRepository playerrepo;

	@Override
	public String registerIPLTeam(IPLTeam team) {
	int idVal=teamrepo.save(team).getTid();	
		return "team saved with player with the id value::"+idVal;
	}

	@Override
	public String registerIPLPlayers(List<IPLPlayer> list) {
		//uese repo
		List<IPLPlayer> savedList=playerrepo.saveAll(list);
		//gather only id values from the saved list
		List<Integer>ids=savedList.stream().map(IPLPlayer::getPid).collect(Collectors.toList());
		return ids.size()+"players and theire team is saved with id values::"+ids;
	}

	@Override
	public List<IPLTeam> showAllTeamsAndPlayeres() {
		List<IPLTeam>list=teamrepo.findAll();
		return list;
	}
	
	

}

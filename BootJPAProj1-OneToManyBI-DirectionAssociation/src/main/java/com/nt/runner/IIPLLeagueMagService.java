package com.nt.runner;

import java.util.List;

import com.nt.entity.IPLPlayer;
import com.nt.entity.IPLTeam;

public interface IIPLLeagueMagService {
	public String registerIPLTeam(IPLTeam team);
	public String registerIPLPlayers(List<IPLPlayer> list);
	public List<IPLTeam> showAllTeamsAndPlayeres();

}

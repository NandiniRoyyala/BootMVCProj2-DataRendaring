package com.nt.service;

import java.util.Set;

import com.nt.entity.IPELPlayer;
import com.nt.entity.IPLTeam;

public interface IIPLLeagueMgmService {
	public String registerIPLTeam(IPLTeam team);

	public void setPlayers(Set<IPELPlayer> of);

}

package com.nt.service;

import java.util.List;

import com.nt.entity.Actor;

public interface IActorMgmtService {
//	public String registorActor(Actor actor);
//	public long showActorCount();
	public String registerActor(List<Actor> list);

	public String insertAll(List<Actor> list);

}

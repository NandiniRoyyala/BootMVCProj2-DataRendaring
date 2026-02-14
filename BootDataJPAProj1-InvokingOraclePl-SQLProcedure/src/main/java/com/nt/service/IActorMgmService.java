package com.nt.service;

import java.util.List;

import com.nt.entity.Actor;

public interface IActorMgmService {
	public List<Actor> showActorsByCategities(String cat1,String cat2,String cat3);

}

package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Actor;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
@Service
public class ActorMgmServiceImp implements IActorMgmService {
	@Autowired
	private EntityManager manager;

	@Override
	public List<Actor> showActorsByCategities(String cat1, String cat2, String cat3) {
		//create Storedprocedurequery object
		StoredProcedureQuery qurey=manager.createStoredProcedureQuery("P_GET_ACTORS_BY_CATEGORIES",Actor.class) ;
		//register the params of pl/sql procedure
		qurey.registerStoredProcedureParameter(1, String.class,ParameterMode.IN);
		qurey.registerStoredProcedureParameter(2, String.class,ParameterMode.IN);
		qurey.registerStoredProcedureParameter(3, String.class,ParameterMode.IN);
		qurey.registerStoredProcedureParameter(4, Object.class,ParameterMode.REF_CURSOR);
		//set values to in params
		qurey.setParameter(1, cat3);
		qurey.setParameter(2, cat3);
		qurey.setParameter(3, cat3);
		//excute the query
		List<Actor> list=qurey.getResultList();
		return list;
	}

}

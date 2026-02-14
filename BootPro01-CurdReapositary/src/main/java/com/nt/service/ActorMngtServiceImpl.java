package com.nt.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Actor;
import com.nt.repositary.IActorRepo;

@Service
public class ActorMngtServiceImpl implements IActorMgmtService {
	@Autowired
	private IActorRepo actorRepo;
	
//	@Override
//	public String registorActor(Actor actor) {
//		System.out.println("actorRepo obj class name::"+actorRepo.getClass()+"......\r\n"
//	                                      +Arrays.toString(actorRepo.getClass().getInterfaces())+"..."+Arrays.toString(actorRepo.getClass().getDeclaredMethods()));
//		
//		
//     //save the object
//		Actor savedActor=actorRepo.save(actor);
//		
//		//get the generated id value
//		int idVal=savedActor.getAid();
//		return "Actor is generated with the id value::"+idVal;
//	}
//
//	@Override
//	public long showActorCount() {
//		long count=actorRepo.count();
//		return count;
//	}

	@Override
	public String registerActor(List<Actor>list) {
		actorRepo.saveAll(list);
		Iterable<Actor> actors=actorRepo.saveAll(list);
		System.out.println(actors.toString());
		List<Integer> ids=new ArrayList();
		actors.forEach(actor->{
			ids.add(actor.getAid());       
		});
		return ids.size()+"no.of actors are savedwith the ids Values::"+ids.toString();
	}

@Override
public String insertAll(List<Actor> list) {
	
	return null;
}

	
	

}

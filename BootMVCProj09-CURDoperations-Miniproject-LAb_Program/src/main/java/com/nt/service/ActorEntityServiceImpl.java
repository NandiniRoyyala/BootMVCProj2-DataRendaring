
package com.nt.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.VO.ActorVO;
import com.nt.entity.ActorEntity;
import com.nt.repository.ActorRepository;

@Service
public class ActorEntityServiceImpl implements ActorEntityService {
	
	@Autowired
	private ActorRepository actorRepo;
	
	@Override
	public List<ActorVO> showAllActors() {
		List<ActorEntity> listEntities=actorRepo.findAll();
		
		List<ActorVO> listVO=new ArrayList();
		
		listEntities.forEach(entity->
		{
			ActorVO vo=new ActorVO();
			BeanUtils.copyProperties(entity, vo);
			listVO.add(vo);
		});
		return listVO;
	}

	@Override
	public String registerActor(ActorVO vo) {
		System.out.println(vo.toString()+"hello");
		//convert vo class object to entity class object
		ActorEntity entity=new ActorEntity();
		BeanUtils.copyProperties(vo, entity);
		entity.setCreatedBy(System.getProperty("os.name"));
		//use repo
		System.out.println(entity);
		int idVal=actorRepo.save(entity).getId();
		return "Actor obj is saved with the id value::"+idVal;
	}

}

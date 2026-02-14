package com.nt.factory;

import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.nt.sbeans.DiselEngine;
import com.nt.sbeans.IEngine;
import com.nt.sbeans.PetrolEngine;

@Component

public class EngineFactory implements FactoryBean<IEngine>{ 
	@Value("${engine.id}")
private String enggid;
	
	@Override
	public IEngine getObject()throws Exception{
		if(enggid.equalsIgnoreCase("pEngine"))
			return new PetrolEngine();
		else if(enggid.equalsIgnoreCase("dEngine"))
			return new DiselEngine();
		else
		throw new IllegalArgumentException("invalid id");
		
		
	}
@Override
public Class<?>getObjectType(){
	return IEngine.class;
	
}
@Override
public boolean isSingleton() {
	return true;

}





}

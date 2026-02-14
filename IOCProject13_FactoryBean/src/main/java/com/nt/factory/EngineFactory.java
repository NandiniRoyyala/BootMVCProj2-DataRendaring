package com.nt.factory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.FactoryBean;

import com.nt.sbeans.DiselEngine;
import com.nt.sbeans.ElectricEngine;
import com.nt.sbeans.PetroleEngine;
import com.nt.sbeans.IEngine;

@Component("eFactory")
public class EngineFactory implements FactoryBean<IEngine> {
	@Value("${engg.type}")
	private String type;
	
	@Override
	public IEngine getObject() throws Exception{
		System.out.println("EngineFactory.getObject()");
		switch(type) {
		case"petrole":
		        return new PetroleEngine();
		case "disel":
		        return new DiselEngine();
		case "electric":
		       return new ElectricEngine();
		default :
			throw new IllegalArgumentException("invalid engine type");	
		
		}
		
				
	}
	@Override
	public Class<?>getObjectType(){
		System.out.println("EngineFactory.getObjectType()");
		return IEngine.class;
	}
	@Override
	public boolean isSingleton() {
		System.out.println("EngineFactory.isSingleton()");
		return true;
		
		
	}

}

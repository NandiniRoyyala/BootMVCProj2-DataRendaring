package com.nt.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySources;
import org.springframework.stereotype.Component;

@Component
	@ComponentScan(basePackages={"com.nt.sbeans","com.nt.factory"})
	@PropertySources(value = {"com/nt/commens/properties" })
	public class AppConfig {
	
	}
	

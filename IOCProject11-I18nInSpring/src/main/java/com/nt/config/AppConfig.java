package com.nt.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.context.support.ResourceBundleMessageSource;

@Configuration
public class AppConfig {
	
	@Bean(name="messageSource")
	public ResourceBundleMessageSource createRBMS() {
		//create resourceBundleMesasageSource
		ResourceBundleMessageSource messageSource=new ResourceBundleMessageSource();
	    messageSource.setBasename("com/nt/commens/myfile");
	    return messageSource;
	}


}

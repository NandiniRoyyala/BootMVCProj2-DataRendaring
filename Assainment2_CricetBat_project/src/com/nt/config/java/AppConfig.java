package com.nt.config.java;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.nt.sbeans.Cricketer;

@Configuration
@ComponentScan("com.nt.sbeans")
public class AppConfig {

	public AppConfig() {
		System.out.println("AppConfig::0-param construtor");
		
	}
	@Bean(name="cbt")
	public Cricketer createDate() {
		System.out.println("AppConfig.cricketer");
		return new Cricketer();
		
	}

}

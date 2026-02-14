package com.nt.Config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "com.nt,sbeans")
@PropertySource("com/nt/commens/info.properties")
public class AppConfig {
	
	

}

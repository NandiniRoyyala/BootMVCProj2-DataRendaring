package com.nt.main;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages="com.nt.sbeans")
@PropertySource({"com/nt/commens/Info1.properties","com/nt/commens/Info.properties"})
public class AppConfig {
	public AppConfig() {
		System.out.println("AppConfig Consteructer is called");
	}

}

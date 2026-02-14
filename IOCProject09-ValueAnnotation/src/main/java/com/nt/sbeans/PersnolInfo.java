package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("Pinfo")
public class PersnolInfo {
	public PersnolInfo() {
		System.out.println("PersnolInfo Constructer is called");
	}
	//inject direct values
	@Value("678946")
	private Integer regno;
	
	@Value("${per.name}")
	private String name;
	
	@Value("${per.id}")
   private Integer id;
	@Value("${per.add}")
	private String add;
	
	@Value("${per.mail}")
	private String mail;
	
	//Inteject the values of system properties
	@Value("${os.name}")
	private String osname;
	
	@Value("${os.version}")
	private String osversion;
	
	
	//Inject the values of environment variables
	@Value("${Path}")
	private String pathdata;
     //to String() alt+shift+s,s
	@Override
	public String toString() {
		return "PersnolInfo [regno=" + regno + ", name=" + name + ",mail=" + mail + ", id=" + id + ", add=" + add + ", osname=" + osname
				+ ", osversion=" + osversion + ", pathdata=" + pathdata + "]";
	}
	
	
	
	
}

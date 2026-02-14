//OracleDB.java

package com.nt.config;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;


import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
public class OracleDBConfig {
	
	@Bean
	@ConfigurationProperties(prefix="ora.ds")
	@Primary
	public DataSource createOracleDB() {
		System.out.println("OracleDBConfig.createOracleDB()");
		return DataSourceBuilder.create().build();
	}
	@Bean(name="oraEmf")
	@Primary
		public LocalContainerEntityManagerFactoryBean createOracleEntityManagerFactoryBEan(EntityManagerFactoryBuilder builder) {
		//prepare JPA properries for hibernate
		Map<String,Object> prop=new HashMap();
		prop.put("hibernate.dialect","org.hibernate.dialect.OracleDialect");
		prop.put("hibernate.hbm2ddl.auto", "update");
		return builder.dataSource(createOracleDB())
				.packages("com.nt.entity.prodentity")
		        .properties(prop)
		        .build();
		
	}

}

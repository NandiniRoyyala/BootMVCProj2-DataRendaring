//OracleDB.java

package com.nt.config;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;




@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(basePackages="com.nt.repository.offersrepo",
                         entityManagerFactoryRef="mysqlEMF",
                         transactionManagerRef="mysqlTxMgmr")
public class musqlBConfig {
	
	@Bean
	@ConfigurationProperties(prefix="mysql.ds")
	
	public DataSource createmysqlDS() {
		System.out.println("musqlBConfig.createmysqlDB()");
		return DataSourceBuilder.create().build();
		
	}
	@Bean(name="mysqlEmf")
	@Primary
		public LocalContainerEntityManagerFactoryBean createEMFOracle(EntityManagerFactoryBuilder builder) {
		//prepare JPA properries for hibernate
		Map<String,Object> property=new HashMap();
		property.put("hibernate.dialect","org.hibernate.dialect.MySQL8Dialect");
		property.put("hibernate.hbm2ddl.auto", "update");
		return builder.dataSource(createmysqlDS())
				.packages("com.nt.entity.offersentity")
		.properties(property)
		.build();
	}
     @Bean(name ="mysqlTxMgmr")
     @Primary
     public  PlatformTransactionManager
                  createMysqlTxMgmr(@Qualifier("mysqlEMF")
                  EntityManagerFactory factory) {
	return new JpaTransactionManager(factory);
     }
}


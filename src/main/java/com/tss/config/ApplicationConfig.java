
package com.tss.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.scheduling.annotation.EnableScheduling;
import javax.sql.DataSource;
/**
 *
 * @author pawel
 */
@Configuration
@EnableScheduling
public class ApplicationConfig {
    
    @Autowired
    private Environment env;
    
    @Bean(name = "dataSourceAuth")
    public DataSource dataSourceAuth(){
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName(env.getProperty("spring.auth.datasource.driverClassName"));
        dataSource.setUrl(env.getProperty("spring.auth.datasource.url"));
        dataSource.setUsername(env.getProperty("spring.auth.datasource.username"));
        dataSource.setPassword(env.getProperty("spring.auth.datasource.password"));
        return dataSource;
    }
}

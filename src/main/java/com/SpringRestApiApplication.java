package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

//@SpringBootApplication(scanBasePackages = {"controller","service","repository","model"})
@SpringBootApplication(scanBasePackages = "com")
public class SpringRestApiApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(SpringRestApiApplication.class, args);
	}
        
        @Autowired
        private JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) throws Exception {
        Integer count=jdbcTemplate.queryForObject("SELECT 1", Integer.class);
        System.out.println(count);
    }
        
        

}

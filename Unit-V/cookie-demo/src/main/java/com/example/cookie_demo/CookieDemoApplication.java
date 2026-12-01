package com.example.cookie_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan
public class CookieDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CookieDemoApplication.class, args);
	}

}

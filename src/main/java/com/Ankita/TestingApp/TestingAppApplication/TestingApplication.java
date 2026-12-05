package com.Ankita.TestingApp.TestingAppApplication;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.Ankita.TestingApp.TestingAppApplication.services.DataService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor 
@SpringBootApplication
public class TestingApplication /*implements CommandLineRunner*/{

//	private final DataService dataService ;

	public static void main(String[] args)  {
		SpringApplication.run(TestingApplication.class, args);
	}

//	@Override
//	public  void run(String... args) throws Exception {
//		System.out.println("The data is :"+dataService.getData());
//	}

}

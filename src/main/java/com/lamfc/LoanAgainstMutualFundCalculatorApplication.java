package com.lamfc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LoanAgainstMutualFundCalculatorApplication {

	public static void main(String[] args) {
		 SpringApplication.run(
				 LoanAgainstMutualFundCalculatorApplication.class,
	                args);
		 System.out.println("Application Started");
	}

}

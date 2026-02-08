package com.example.demo.service;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class ServiceClass {
	 
	public int result(int num1, int num2, String action) {
		switch(action) {
		
		case "add":
			return num1 + num2;
		
		case "sub":
			return num1 - num2;
			
		case "mul":
			return num1 * num2;
			
		case "div":
			return num1 / num2;

		}
		return 0;
	}

}

package com.example.demo.controller;

import java.lang.annotation.Retention;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.service.ServiceClass;

@Controller
public class ContollerClass {

	@Autowired
	ServiceClass service;
	
	@GetMapping("/")
	String firstPage() {
		return "index";
	}
	
	@RequestMapping("/calculator")
	String resultSet(@RequestParam int num1, @RequestParam int num2, @RequestParam String action, Model m) {
		int res=  service.result(num1, num2, action);
		m.addAttribute("value", res);
		return "result";
	}
}

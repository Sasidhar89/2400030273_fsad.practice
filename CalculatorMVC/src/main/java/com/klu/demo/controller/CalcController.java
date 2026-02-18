package com.klu.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klu.demo.service.CalcService;

@RestController
@RequestMapping("/calculator")
public class CalcController {
	@Autowired
	private CalcService service;
	
	//ADDITION - RequestParam
	//URL: http://localhost:8080/calculator/add?a=10&b=5
	@RequestMapping("/add")
	public int add(@RequestParam int a,@RequestParam int b) {
		return service.add(a, b);
	}
	
	//SUBTRACT - PathVariable
	//URL: http://localhost:8080/calculator/subtract/20/5
	@RequestMapping("/subtract/{a}/{b}")
	public int subtract(@PathVariable int a,@PathVariable int b) {
		return service.subtract(a, b);
	}

	//MULTIPLICATION - PathVariable
	//URL: http://localhost:8080/calculator/multiply/4/6
	@RequestMapping("/multiply/{a}/{b}")
	public int multiply(@PathVariable int a,@PathVariable int b) {
		return service.multiply(a, b);
	}
	
	//DIVISION - RequestParam
	//URL: http://localhost:8080/calculator/divide/45/6
	@RequestMapping("/divide/{a}/{b}")
	public double divide(@PathVariable int a,@PathVariable int b) {
		return service.divide(a, b);
	}
	
	//MODULO - PathVariable
	//URL: http://localhost:8080/calculator/modulo/4/6
	@RequestMapping("/modulo/{a}/{b}")
	public int modulo(@PathVariable int a,@PathVariable int b) {
		return service.modulo(a, b);
	}
	
		
}

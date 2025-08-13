package com.demo.ms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.ms.service.ServiceMs;

import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@RequestMapping("api/v1")
@ApiResponse
public class ControllerFrB {
	
	@Autowired
	private ServiceMs serviceMs;
	@ApiResponse(responseCode = "200", description = "Successful greeting")	
	@GetMapping(value = "/say")
	public String hello(@RequestParam("message") String  message) {
		
		
		return serviceMs.sayHello(message);
	}

}

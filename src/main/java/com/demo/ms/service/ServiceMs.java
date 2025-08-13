package com.demo.ms.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ServiceMs {
	
	 private static final Logger logger = LoggerFactory.getLogger(ServiceMs.class);
	
	public String sayHello(String msg) {
		
		logger.info("service method called !!!!");
		
		return msg;
	}

}

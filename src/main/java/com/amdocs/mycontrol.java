package com.amdocs;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class mycontrol {
	@GetMapping("/")
		
	public String Home() {
		return "Welcome to jenkin demo controller";
	}
}

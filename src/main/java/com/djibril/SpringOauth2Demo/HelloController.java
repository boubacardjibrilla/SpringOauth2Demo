package com.djibril.SpringOauth2Demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class HelloController {
	
	@GetMapping("/")
	public String greet() {
		return "Hello Good Morning";
	}
	

}

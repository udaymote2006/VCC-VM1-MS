package com.example.demo1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@RestController
public class Demo1Application {

	public static void main(String[] args) {
		SpringApplication.run(Demo1Application.class, args);
	}

	// Making the Bean static allows Spring to create it without
	// needing an instance of Demo1Application first.
	@Bean
	public static RestTemplate restTemplate() {
		return new RestTemplate();
	}

	private final RestTemplate restTemplate;

	// Constructor injection
	public Demo1Application(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;
	}

	@GetMapping("/consume")
	public String callService() {
		// VM-2 IP address (update this based on your VirtualBox settings)
		String demo2Url = "http://192.168.1.12:8081/hello";

		try {
			return restTemplate.getForObject(demo2Url, String.class);
		} catch (Exception e) {
			return "Error: Could not connect to Demo2. Ensure VM-2 is running and reachable.";
		}
	}
}
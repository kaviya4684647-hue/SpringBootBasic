package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Login {
	@GetMapping("/login")
	public String login(@RequestParam String username,@RequestParam int Password) {
		if(username.equals("admin123")) {
			return"Login Succesfull";
		}
		else {
			return"invalid Credentials";
		}
	}
}


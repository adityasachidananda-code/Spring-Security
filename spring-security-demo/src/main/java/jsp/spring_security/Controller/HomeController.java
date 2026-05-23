package jsp.spring_security.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController 
{
	@GetMapping("/home")
	public ResponseEntity<String> homePage()
	{
		return new ResponseEntity<String>("Welcome to Home Page...." , HttpStatus.OK); 
	}
	
	
	@GetMapping("/browse")
	public ResponseEntity<String> searchEngine()
	{
		return new ResponseEntity<String>("Search for Anything...." , HttpStatus.OK);
	}
}

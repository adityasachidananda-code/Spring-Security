package jsp.spring_security.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jsp.spring_security.Entity.Users;
import jsp.spring_security.Service.UsersService;

@RestController
@RequestMapping("/api/user")
public class UsersController 
{
	@Autowired
	UsersService usersService;
	
	
	@PostMapping
	public ResponseEntity<Users> createUser(@RequestBody Users users)
	{
		return new ResponseEntity<Users>(usersService.createUsers(users),HttpStatus.OK);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Users>> getAllUsers()
	{
		return new ResponseEntity<List<Users>>(usersService.getAllUsers(), HttpStatus.FOUND);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Users> getUserById(@PathVariable Integer id)
	{
		return new ResponseEntity<Users>(usersService.getUserById(id) , HttpStatus.FOUND);
	}
	
}

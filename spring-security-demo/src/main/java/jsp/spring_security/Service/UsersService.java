package jsp.spring_security.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jsp.spring_security.Entity.Users;
import jsp.spring_security.Exception.ResourceNotFoundException;
import jsp.spring_security.Repository.UsersRepository;

@Service
public class UsersService 
{
	@Autowired
	UsersRepository userRepository; 
	
	public Users createUsers(Users user)
	{
		
		return userRepository.save(user);
	}
	
	public List<Users> getAllUsers()
	{
		List<Users> users = userRepository.findAll();
		if(!users.isEmpty())
		{
			return users;
		}
		else
		{
			throw new ResourceNotFoundException("No Record's of User are present");
		}
	}
	
	public Users getUserById(Integer id)
	{
		Optional<Users> opt = userRepository.findById(id);
		if(opt.isPresent())
		{
			return opt.get();
		}
		else
		{
			throw new ResourceNotFoundException("Id is invalid");
		}
	}
}

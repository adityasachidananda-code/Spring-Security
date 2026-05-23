package jsp.spring_security.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import jsp.spring_security.CustomUserDetails;
import jsp.spring_security.Entity.Users;
import jsp.spring_security.Repository.UsersRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService
{
	@Autowired
	private UsersRepository usersRepository;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException 
	{
		Optional<Users> opt = usersRepository.findByUsername(username);
		if(opt.isPresent())
		{
			return new CustomUserDetails(opt.get());
		}
		else
		{
			throw new UsernameNotFoundException("Username does not Exist");
		}
	}
	
}

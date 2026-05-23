package jsp.spring_security;

import java.util.Arrays;
import java.util.Collection;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jsp.spring_security.Entity.Users;

public class CustomUserDetails implements UserDetails
{
	private Users users;
	
	public CustomUserDetails(Users users)
	{
		this.users = users;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() 
	{
		return Arrays.asList(new SimpleGrantedAuthority(users.getRole()));
	}

	@Override
	public @Nullable String getPassword() 
	{
		return users.getPassword();
	}

	@Override
	public String getUsername() 
	{
		return users.getUsername();
	}
}

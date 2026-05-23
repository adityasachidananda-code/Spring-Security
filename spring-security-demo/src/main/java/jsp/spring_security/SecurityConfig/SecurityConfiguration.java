package jsp.spring_security.SecurityConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity // enables customized security config
public class SecurityConfiguration 
{
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http)
	{
		http
			.csrf(csrf -> csrf.disable()) //protects browser-based application from malicious put/post/delete request disabled as REST APIs are state less in nature 
			.authorizeHttpRequests(auth -> auth // defines who can access the url
					.anyRequest() // any request which comes should be authenticated and authorized
					.authenticated())// user credentials is verified 
			.httpBasic(Customizer.withDefaults());// provides http
		return http.build();// returns object of SecurityFilterChain
	}
	
	
	@Autowired
	private UserDetailsService userDetailsService;
	
	@Bean
	//DaoAuthenticationProvider is used here to perform DataBase Authentication
	public DaoAuthenticationProvider daoAuthenticationProvider()
	{
		DaoAuthenticationProvider dao = new DaoAuthenticationProvider(userDetailsService); // pass the object of UserDetailsService to fetch user info from DB 
		dao.setPasswordEncoder(NoOpPasswordEncoder.getInstance()); // verifies the password
		return dao;
	}
}

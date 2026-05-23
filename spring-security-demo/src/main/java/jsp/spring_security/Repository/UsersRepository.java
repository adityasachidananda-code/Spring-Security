package jsp.spring_security.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.spring_security.Entity.Users;

public interface UsersRepository extends JpaRepository<Users, Integer> 
{

	Optional<Users> findByUsername(String username);

}

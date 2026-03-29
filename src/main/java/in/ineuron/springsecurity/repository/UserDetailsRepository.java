package in.ineuron.springsecurity.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import in.ineuron.springsecurity.entity.User;

@Repository
public interface UserDetailsRepository extends CrudRepository<User, Long> {
	
	Optional<User> findByUserName(String userName);

}

package in.ineuron.springsecurity.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import in.ineuron.springsecurity.repository.UserDetailsRepository;

@Service
public class CustomerDetailService implements UserDetailsService {

	@Autowired
	private UserDetailsRepository userRepo;
	
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return userRepo.findByUserName(username).
				orElseThrow(() -> new UsernameNotFoundException("Given User name is not there in DB"));
		
		
	}

}

package in.ineuron.springsecurity.configuration;

import org.springframework.context.annotation.Bean;
import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import in.ineuron.springsecurity.service.CustomerDetailService;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain authentication(HttpSecurity http) throws Exception
	{
		/*Used to access all the controllers 
		http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated()).httpBasic(withDefaults());
		return http.build();*/
		
		
		/*Only allowing some methods to access without authentication*/
		http.authorizeHttpRequests(auth -> 
		auth.requestMatchers("/api/sbi/home","/api/sbi/offers").permitAll().requestMatchers("/api/sbi/balance").hasRole("ADMIN")
		.requestMatchers("/api/sbi/transaction").hasRole("USER")
		.anyRequest().authenticated())
		.httpBasic(withDefaults());
		
		return http.build();
		
	}
    
    @Bean
    public PasswordEncoder passwordEncoder()
    {
    	return new BCryptPasswordEncoder();
    }
    
    @Bean
    public AuthenticationManager authenticationProvider(
            CustomerDetailService customerDetailService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider daoProvider =
                new DaoAuthenticationProvider(customerDetailService);
        daoProvider.setPasswordEncoder(passwordEncoder);

        return new ProviderManager(daoProvider);
    }

}

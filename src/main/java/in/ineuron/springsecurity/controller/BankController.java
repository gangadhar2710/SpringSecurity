package in.ineuron.springsecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/api/sbi")
public class BankController {
	
	
	
	@GetMapping("/home")
	public String homePage()
	{
		return "Welcome to SBI Home Page";
	}
	
	@GetMapping("/transaction")
	public String transactionPage()
	{
		return "Do you want to transfer the amount?";
	}
	

	@GetMapping("/balance")
	public String balancePage()
	{
		return "Your balance is : 20,00,0000";
	}
		

		@GetMapping("/offers")
		public String offersPage()
		{
			return "Click here to know about offers";
		

}
}

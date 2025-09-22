package FlipKart.example.PaymentService;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class CreditCard implements PaymentsService{

	@Override
	public void makepayment() {
		System.out.println("This Payment done by credit card");
		
	}

}

package FlipKart.example.PaymentService;

import org.springframework.stereotype.Component;

@Component("upi")
public class UpiPayment implements PaymentsService {

	@Override
	public void makepayment() {
		System.out.print("This Payment done by UPI");
		
	}

}

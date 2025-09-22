package FlipKart.example.PaymentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class DoPayment {
	@Autowired
	@Qualifier("upi")
 private PaymentsService service;
 public void DoTransaction() {
	 service.makepayment();
 }
}

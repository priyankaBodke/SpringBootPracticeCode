package FlipKart.example.PaymentService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class PaymentServiceApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(PaymentServiceApplication.class, args);
		DoPayment payment=context.getBean(DoPayment.class);
		payment.DoTransaction();
	}

}

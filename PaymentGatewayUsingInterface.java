package com.nit.interface_factory_method;

public class PaymentGatewayUsingInterface {

	public static void main(String[] args) {
		String PaymentType=IO.readln("Enter Payment Type [CreditCard / UPI]: ");
		PaymentGateway PG=new PaymentGateway ();
		Payment a=PG.initiatePayment(PaymentType);
		a.processPayment();
		a.applyDiscount();
		
	}

}
interface Payment{
	public abstract void processPayment();
	public abstract void applyDiscount();
	
	
}
class CreditCardPayment implements Payment{

	@Override
	public void processPayment() {
		IO.println("Initiating Credit Card payment");
		IO.println("Processing Credit Card payment...");
		
		
	}

	@Override
	public void applyDiscount() {
		IO.println("Applying 10% discount for Credit Card payment\r\n"
				+ "");
		
	}
	
}
 
class UPIPayment  implements Payment{

	@Override
	public void processPayment() 
	{	IO.println("Initiating UPI payment");
		IO.println("Processing UPI payment...");
	}

	@Override
	public void applyDiscount() 
	{
		IO.println("Applying 5% discount for UPI payment\r\n"
				+ "");

	}
}
class PaymentGateway {
	
	public Payment initiatePayment(String  paymentType)
	
	{
		if( paymentType.equalsIgnoreCase("CreditCardPayment")) 
		{
			
			return new CreditCardPayment();
		}
		else if(paymentType.equalsIgnoreCase("UPIPayment"))
		{
			
			return new UPIPayment();
		}
		else {
			IO.println("Invalid payment type selected!");
			System.exit(0);
		}
		return null;

	}
}

